package ma.enset.bank;
import jakarta.validation.constraints.*; import java.math.BigDecimal;
public record AccountRequest(@NotNull @DecimalMin("0.00") BigDecimal balance,@NotBlank @Pattern(regexp="[A-Z]{3}") String currency,@NotNull AccountType type, Long customerId){}
