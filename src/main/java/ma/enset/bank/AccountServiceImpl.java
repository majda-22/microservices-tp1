package ma.enset.bank;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.*; import java.time.Instant;
@Service @Transactional public class AccountServiceImpl implements AccountService {
 private final BankAccountRepository accounts; private final CustomerRepository customers; private final AccountMapper mapper;
 public AccountServiceImpl(BankAccountRepository a,CustomerRepository c,AccountMapper m){accounts=a;customers=c;mapper=m;}
 private BankAccount find(String id){return accounts.findById(id).orElseThrow(()->new NoSuchElementException("Compte introuvable : "+id));}
 private void assign(BankAccount a,AccountRequest r){if(r.balance()==null||r.balance().signum()<0||r.currency()==null||!r.currency().matches("[A-Z]{3}")||r.type()==null)throw new IllegalArgumentException("Solde, devise ou type invalide");mapper.update(a,r);a.setCustomer(r.customerId()==null?null:customers.findById(r.customerId()).orElseThrow(()->new NoSuchElementException("Client introuvable")));}
 @Transactional(readOnly=true) public List<AccountResponse> all(){return accounts.findAll().stream().map(mapper::response).toList();}
 @Transactional(readOnly=true) public AccountResponse get(String id){return mapper.response(find(id));}
 public AccountResponse create(AccountRequest r){BankAccount a=new BankAccount();a.setId(UUID.randomUUID().toString());a.setCreatedAt(Instant.now());assign(a,r);return mapper.response(accounts.save(a));}
 public AccountResponse update(String id,AccountRequest r){BankAccount a=find(id);assign(a,r);return mapper.response(a);}
 public boolean delete(String id){accounts.delete(find(id));return true;}
}
