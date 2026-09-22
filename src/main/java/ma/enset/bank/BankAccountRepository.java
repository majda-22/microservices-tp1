package ma.enset.bank;
import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.rest.core.annotation.*; import org.springframework.data.repository.query.Param; import java.util.List;
@RepositoryRestResource(path="accounts",excerptProjection=AccountProjection.class)
public interface BankAccountRepository extends JpaRepository<BankAccount,String> {
 @RestResource(path="byType") List<BankAccount> findByType(@Param("type") AccountType type);
}
