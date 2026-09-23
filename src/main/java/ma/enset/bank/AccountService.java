package ma.enset.bank;
import java.util.List;
public interface AccountService { List<AccountResponse> all(); AccountResponse get(String id); AccountResponse create(AccountRequest request); AccountResponse update(String id,AccountRequest request); boolean delete(String id); }
