package ma.enset.bank;
import org.springframework.data.rest.core.config.Projection; import java.math.BigDecimal;
@Projection(name="summary",types=BankAccount.class) public interface AccountProjection { String getId(); BigDecimal getBalance(); String getCurrency(); AccountType getType(); }
