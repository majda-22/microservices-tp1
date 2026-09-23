package ma.enset.bank;
import org.springframework.stereotype.Component;
@Component public class AccountMapper {
 public AccountResponse response(BankAccount a){return new AccountResponse(a.getId(),a.getCreatedAt(),a.getBalance(),a.getCurrency(),a.getType(),a.getCustomer()==null?null:a.getCustomer().getId());}
 public void update(BankAccount a, AccountRequest r){a.setBalance(r.balance());a.setCurrency(r.currency());a.setType(r.type());}
}
