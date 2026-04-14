package com.philasande.personalfinancetracker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final BankAccount account = new BankAccount();

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("balance", account.getBalance());
        model.addAttribute("transactions", account.getTransactions());
        return "home";
    }

    @PostMapping("/deposit")
    public String deposit(@RequestParam("amount") double amount, Model model) {
        try {
            account.deposit(amount);
            model.addAttribute("success", "✅ Successfully deposited R " + String.format("%.2f", amount));
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", "❌ " + e.getMessage());
        }
        model.addAttribute("balance", account.getBalance());
        model.addAttribute("transactions", account.getTransactions());
        return "home";
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam("amount") double amount, Model model) {
        try {
            account.withdraw(amount);
            model.addAttribute("success", "✅ Successfully withdrew R " + String.format("%.2f", amount));
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", "❌ " + e.getMessage());
        }
        model.addAttribute("balance", account.getBalance());
        model.addAttribute("transactions", account.getTransactions());
        return "home";
    }

    @PostMapping("/clear")
    public String clear(Model model) {
        account.clearTransactions();
        model.addAttribute("success", "✅ All transactions cleared.");
        model.addAttribute("balance", account.getBalance());
        model.addAttribute("transactions", account.getTransactions());
        return "home";
    }
}