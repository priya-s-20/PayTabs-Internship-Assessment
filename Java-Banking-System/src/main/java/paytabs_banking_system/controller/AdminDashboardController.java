package paytabs_banking_system.controller;

import paytabs_banking_system.repository.TransactionRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/transactions/admin")
public class AdminDashboardController {

    private final TransactionRepository transactionRepository;

    public AdminDashboardController(
            TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {

        model.addAttribute(
                "transactions",
                transactionRepository.findAll()
        );

        return "admin-transactions";
    }
}
