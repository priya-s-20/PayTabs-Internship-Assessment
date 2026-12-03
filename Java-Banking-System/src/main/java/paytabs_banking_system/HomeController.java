package paytabs_banking_system;

import paytabs_banking_system.repository.TransactionRepository;
import paytabs_banking_system.repository.CardRepository;
import paytabs_banking_system.model.Card;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;

@Controller
public class HomeController {

    private final CardRepository cardRepository;
    private final TransactionRepository transactionRepository;

    public HomeController(CardRepository cardRepository,
                          TransactionRepository transactionRepository) {
        this.cardRepository = cardRepository;
        this.transactionRepository = transactionRepository;
    }

    @GetMapping("/")
    public String home(Model model, Authentication authentication) {

        model.addAttribute("appName", "PayTabs Banking System");

        if (authentication != null) {

            String username = authentication.getName();
            model.addAttribute("username", username);

            boolean isAdmin = authentication.getAuthorities()
                    .stream()
                    .anyMatch(authority ->
                            authority.getAuthority().equals("ROLE_ADMIN"));

            model.addAttribute("isAdmin", isAdmin);

            if (!isAdmin) {
                Card customerCard =
                        cardRepository.findCardForUsername(username);

                model.addAttribute("customerCard", customerCard);

                if (customerCard != null) {
                    model.addAttribute(
                            "transactions",
                            transactionRepository.findByCardNumber(
                                    customerCard.getCardNumber()
                            )
                   );
                }
            }
        }

        return "home";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
