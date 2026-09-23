package ma.enset.bank;
import org.springframework.stereotype.Controller; import org.springframework.graphql.data.method.annotation.*; import org.springframework.transaction.annotation.Transactional; import java.util.*;
@Controller @Transactional(readOnly=true) public class BankAccountGraphQLController {
 private final AccountService service; private final CustomerRepository customers; private final BankAccountRepository accounts; private final AccountMapper mapper;
 public BankAccountGraphQLController(AccountService s,CustomerRepository c,BankAccountRepository a,AccountMapper m){service=s;customers=c;accounts=a;mapper=m;}
 @QueryMapping public List<AccountResponse> accountsList(){return service.all();}
 @QueryMapping public AccountResponse bankAccountById(@Argument String id){return service.get(id);}
 @QueryMapping public List<Customer> customers(){return customers.findAll();}
 @SchemaMapping(typeName="BankAccount") public Customer customer(AccountResponse a){return a.customerId()==null?null:customers.findById(a.customerId()).orElse(null);}
 @SchemaMapping(typeName="Customer") public List<AccountResponse> bankAccounts(Customer c){return accounts.findAll().stream().filter(a->a.getCustomer()!=null&&a.getCustomer().getId().equals(c.getId())).map(mapper::response).toList();}
 @MutationMapping @Transactional public AccountResponse addAccount(@Argument AccountRequest bankAccount){return service.create(bankAccount);}
 @MutationMapping @Transactional public AccountResponse updateAccount(@Argument String id,@Argument AccountRequest bankAccount){return service.update(id,bankAccount);}
 @MutationMapping @Transactional public boolean deleteAccount(@Argument String id){return service.delete(id);}
}
