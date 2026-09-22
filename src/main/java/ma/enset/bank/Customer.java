package ma.enset.bank;
import jakarta.persistence.*; import lombok.*; import java.util.*; import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity @Getter @Setter @NoArgsConstructor public class Customer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String name;
 @OneToMany(mappedBy="customer") @JsonIgnore private List<BankAccount> bankAccounts=new ArrayList<>();
 public Customer(String name){this.name=name;}
}
