package ma.enset.bank;
import org.springframework.web.bind.annotation.*; import org.springframework.http.*; import jakarta.validation.Valid; import java.util.List;
@RestController @RequestMapping("/api/accounts") public class AccountRestController {
 private final AccountService service; public AccountRestController(AccountService s){service=s;}
 @GetMapping public List<AccountResponse> all(){return service.all();}
 @GetMapping("/{id}") public AccountResponse get(@PathVariable String id){return service.get(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public AccountResponse create(@Valid @RequestBody AccountRequest r){return service.create(r);}
 @PutMapping("/{id}") public AccountResponse update(@PathVariable String id,@Valid @RequestBody AccountRequest r){return service.update(id,r);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable String id){service.delete(id);}
}
