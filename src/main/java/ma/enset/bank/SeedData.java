package ma.enset.bank;
import org.springframework.context.annotation.*; import org.springframework.boot.CommandLineRunner; import java.math.BigDecimal;
@Configuration public class SeedData {
 @Bean CommandLineRunner seed(CustomerRepository customers,AccountService service){return args->{for(String name:new String[]{"Majda Ait Lamouden","Salma Idrissi","Youssef Alami","Nora Bennani"}){Customer c=customers.save(new Customer(name));for(int i=0;i<3;i++)service.create(new AccountRequest(new BigDecimal("1000.00").multiply(BigDecimal.valueOf(i+1)),"MAD",i%2==0?AccountType.CURRENT_ACCOUNT:AccountType.SAVING_ACCOUNT,c.getId()));}};}
}
