package paytabs_banking_system.controller;

import paytabs_banking_system.model.Card;
import paytabs_banking_system.repository.CardRepository;
import paytabs_banking_system.service.TransactionService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;

@Controller
@RequestMapping("/customer")
public class CustomerTransactionController {

    private final CardRepository cardRepository;
    private final TransactionService transactionService;

    public CustomerTransactionController(
            CardRepository cardRepository,
            TransactionService transactionService) {

        this.cardRepository = cardRepository;
        this.transactionService = transactionService;
    }

    @PostMapping("/topup")
    @PreAuthorize("hasRole('CUSTOMER')")
    public String topUp(
            @RequestParam String pin,
            @RequestParam double amount,
            Authentication authentication,
            Model model) {

        Card card = cardRepository.findCardForUsername(
                authentication.getName());

        if (card == null) {
            return "redirect:/";
        }

        String result = transactionService.processTransaction(
                card.getCardNumber(),
                pin,
                "TOPUP",
                amount
        );

        if ("Transaction successful!".equals(result)) {
            return "redirect:/?topupSuccess";
        }

        model.addAttribute("appName", "PayTabs Banking System");
        model.addAttribute("username", authentication.getName());
        model.addAttribute("isAdmin", false);
        model.addAttribute("customerCard", card);
        model.addAttribute("topupError", result);

        return "home";
    }
}
