package ma.enset.bank;
import org.springframework.stereotype.Controller;import org.springframework.web.bind.annotation.GetMapping;
@Controller public class GraphiqlPage {@GetMapping("/graphiql") public String graphiql(){return "redirect:/graphiql.html";}}
