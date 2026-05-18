package com.example.finance_tracker.controller;

import com.example.finance_tracker.model.Transaction;
import com.example.finance_tracker.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.finance_tracker.service.GeminiService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionRepository repo;

    @Autowired
    private GeminiService geminiService;

    @PostMapping
    public Transaction addTransaction(@RequestBody Transaction t) {
        return repo.save(t);
    }

    @GetMapping
    public List<Transaction> getAll() {
        return repo.findAll();
    }


    @GetMapping("/total")
    public double getTotalSpending() {
        List<Transaction> transactions = repo.findAll();

        double total = 0;

        for (Transaction t : transactions) {
            total += t.getAmount();
        }

        return total;
    }

    @GetMapping("/category-summary")
    public Map<String, Double> getCategorySummary() {

        List<Transaction> transactions = repo.findAll();

        Map<String, Double> summary = new HashMap<>();

        for (Transaction t : transactions) {

            String category = t.getCategory();

            summary.put(
                    category,
                    summary.getOrDefault(category, 0.0) + t.getAmount()
            );
        }

        return summary;
    }
    @GetMapping("/insights")
    public String getInsights() {

        List<Transaction> transactions = repo.findAll();

        StringBuilder data = new StringBuilder();

        for (Transaction t : transactions) {

            data.append("Category: ")
                    .append(t.getCategory())
                    .append(", Amount: ")
                    .append(t.getAmount())
                    .append("\n");
        }

        return geminiService.getFinancialInsights(data.toString());
    }
    @DeleteMapping("/{id}")
    public String deleteTransaction(@PathVariable Long id) {

        repo.deleteById(id);

        return "Transaction deleted successfully";
    }
    @GetMapping("/top-category")
    public String getTopCategory() {

        List<Transaction> transactions = repo.findAll();

        Map<String, Double> summary = new HashMap<>();

        for (Transaction t : transactions) {

            summary.put(
                    t.getCategory(),
                    summary.getOrDefault(
                            t.getCategory(),
                            0.0
                    ) + t.getAmount()
            );
        }

        String topCategory = "";
        double max = 0;

        for (Map.Entry<String, Double> entry : summary.entrySet()) {

            if (entry.getValue() > max) {
                max = entry.getValue();
                topCategory = entry.getKey();
            }
        }

        return topCategory;
    }
    @GetMapping("/count")
    public long getTransactionCount() {

        return repo.count();
    }
}