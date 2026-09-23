package ma.enset.bank;
import java.math.BigDecimal; import java.time.Instant;
public record AccountResponse(String id, Instant createdAt, BigDecimal balance, String currency, AccountType type, Long customerId){}
