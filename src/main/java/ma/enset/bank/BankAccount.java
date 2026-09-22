package ma.enset.bank;
import jakarta.persistence.*; import lombok.*; import java.math.BigDecimal; import java.time.Instant;
@Entity @Getter @Setter @NoArgsConstructor public class BankAccount {
 @Id private String id;
 private Instant createdAt;
 @Column(precision=19,scale=2,nullable=false) private BigDecimal balance;
 private String currency;
 @Enumerated(EnumType.STRING) private AccountType type;
 @ManyToOne(fetch=FetchType.LAZY) private Customer customer;
}
