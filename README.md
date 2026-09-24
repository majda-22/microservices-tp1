# TP1 — Microservice de gestion des comptes bancaires

**Réalisé par : Majda Ait Lamouden**  
**Filière : II-BDCC 3**  
**Module : Systèmes Distribués et DevOps**

## Objectif

Ce travail met en œuvre un microservice bancaire avec Spring Boot. Le même domaine est accessible par trois interfaces : une API REST explicite, une API Spring Data REST et une API GraphQL. Cette organisation permet de comparer les contrats d'échange sans dupliquer la logique métier.

## Environnement et démarrage

Le projet utilise Java 17 (compatible avec le runtime 21), Maven 3.9, Spring Boot 3.3.5, Spring Data JPA, H2, Lombok, Spring for GraphQL et Springdoc OpenAPI 2.6.0.

```bash
mvn clean verify
java -jar target/bank-account-service-1.0.0.jar
```

Le service écoute sur **8181**. Ce port évite un conflit avec les applications déjà présentes sur la machine. La base `jdbc:h2:mem:account-db` est recréée à chaque démarrage ; les données de démonstration ne constituent donc pas un stockage durable.

| Interface | Adresse locale |
|---|---|
| Swagger UI | http://localhost:8181/swagger-ui/index.html |
| REST métier | http://localhost:8181/api/accounts |
| Data REST | http://localhost:8181/data/accounts |
| Recherche par type | http://localhost:8181/data/accounts/search/byType?type=SAVING_ACCOUNT |
| Projection paginée | http://localhost:8181/data/accounts?projection=summary&page=0&size=2 |
| GraphiQL | http://localhost:8181/graphiql |
| GraphQL | http://localhost:8181/graphql |
| Console H2 | http://localhost:8181/h2-console |

## Modèle et séparation des responsabilités

```mermaid
flowchart LR
  REST[Contrôleur REST] --> Service[AccountService]
  GraphQL[Contrôleur GraphQL] --> Service
  Service --> Mapper[AccountMapper et DTO]
  Service --> Repository[BankAccountRepository]
  DataREST[Spring Data REST] --> Repository
  Repository --> H2[(H2)]
```

Un client possède plusieurs comptes. Chaque compte comporte un UUID, une date de création, un solde, une devise, un type et une référence au client. Les montants utilisent `BigDecimal` et une colonne décimale de précision 19 et d'échelle 2, afin d'éviter les approximations des nombres flottants dans les traitements métier.

La relation `Customer.bankAccounts` est ignorée par Jackson pour prévenir les cycles de sérialisation REST. GraphQL expose cette relation au moyen de résolveurs dédiés ; la profondeur de lecture est déterminée par la requête du client.

Les DTO distinguent les champs reçus de ceux calculés par le service. `AccountMapper` centralise la conversion. Les opérations d'écriture sont transactionnelles ; les lectures portent une transaction en lecture seule. Le service refuse un solde négatif, une devise autre qu'un code de trois lettres majuscules et un client inexistant.

## API REST et documentation interactive

L'API métier propose les opérations suivantes :

| Méthode | Ressource | Résultat attendu |
|---|---|---|
| GET | `/api/accounts` | Liste des comptes, 200 |
| GET | `/api/accounts/{id}` | Compte demandé, 200 ou 404 |
| POST | `/api/accounts` | Création, 201 |
| PUT | `/api/accounts/{id}` | Remplacement des données métier, 200 |
| DELETE | `/api/accounts/{id}` | Suppression, 204 |

Exemple de corps de création :

```json
{"balance":450.00,"currency":"MAD","type":"CURRENT_ACCOUNT","customerId":1}
```

`PUT` attend les champs métier complets. Un contenu invalide produit une réponse 400. Les ressources absentes retournent une réponse 404 avec un détail exploitable. L'UUID et la date de création restent calculés côté serveur.

La capture suivante montre une lecture réellement exécutée depuis Swagger UI, avec le code HTTP et les données retournées.

![Exécution de GET dans Swagger UI](screenshots/01-swagger.png)

## Spring Data REST et projections

Le dépôt fournit pagination, tri et recherche par type. La projection `summary` sélectionne l'identifiant, le solde, la devise et le type. Elle constitue une vue prédéfinie, tandis que GraphQL laisse le consommateur choisir ses champs à chaque requête.

![Projection paginée exposée par Spring Data REST](screenshots/04-data-rest.png)

Spring Data REST accède directement aux dépôts : son exposition CRUD illustre le mécanisme demandé dans le sujet, mais elle ne traverse pas `AccountService`. Une application bancaire destinée à la production limiterait ses opérations d'écriture pour imposer toutes les règles métier au même endroit.

## Interface GraphQL

GraphiQL est servi avec des bibliothèques de versions fixées et stockées localement. Son fonctionnement ne dépend donc pas d'une redirection CDN vers une nouvelle version incompatible. Les notices des bibliothèques sont conservées dans `static/vendor`.

Le schéma fournit `accountsList`, `bankAccountById` et `customers`, ainsi que les mutations `addAccount`, `updateAccount` et `deleteAccount`. Les mutations réutilisent le service métier. La requête ci-dessous parcourt les clients et leurs comptes :

```graphql
query {
  customers {
    id
    name
    bankAccounts { id balance currency }
  }
}
```

![Requête relationnelle exécutée dans GraphiQL](screenshots/02-graphql.png)

Les erreurs métier connues sont traduites en erreurs GraphQL explicites. Les exceptions techniques imprévues conservent le traitement standard qui masque leurs détails internes.

## Persistance et vérification

Le jeu de données contient quatre clients et douze comptes. La console H2 utilise l'URL JDBC `jdbc:h2:mem:account-db`, l'utilisateur `sa` et un mot de passe vide.

![Lecture SQL des comptes dans la console H2](screenshots/03-h2.png)

Les tests d'intégration démarrent un véritable serveur HTTP sur un port aléatoire. Ils vérifient la recherche DAO par type, le cycle REST création–modification–suppression, la réponse 404 après suppression, le rejet des soldes négatifs, une requête GraphQL relationnelle, le message d'erreur GraphQL, la projection Data REST et la disponibilité du contrat OpenAPI. Les résultats sont consignés dans `verification/results.txt`.

## Bilan

Les trois interfaces partagent le même modèle persistant. L'API REST offre un contrat stable au travers des DTO ; Data REST accélère l'exposition des dépôts ; GraphQL permet une lecture adaptée aux besoins du client. La séparation entre contrôleurs, service, mapper et dépôts facilite l'évolution du microservice. L'authentification, la persistance durable et la maîtrise des requêtes relationnelles à grande échelle restent des prolongements nécessaires avant un déploiement réel.
