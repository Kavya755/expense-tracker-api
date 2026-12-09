package com.kavya.expensetracker_api.controller;
import com.kavya.expensetracker_api.service.ExpenseService;
import com.kavya.expensetracker_api.model.Transaction;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/transactions")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping
    public List<Transaction> getAll() {
        return expenseService.getAllTransactions();
    }

    @PostMapping
    public Transaction add(@Valid @RequestBody Transaction transaction) {
        return expenseService.addTransaction(transaction);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        if (expenseService.deleteTransaction(id)) {
            return ResponseEntity.ok("Deleted");
        }
        return ResponseEntity.status(404).body("Transaction not found");
    }

    @GetMapping("/total")
    public double getTotal() {
        return expenseService.getTotalSpent();
    }

    @GetMapping("/report")
    public Map<String, Double> getReport() {
        return expenseService.getCategoryReport();
    }

    @PutMapping("/limit")
    public ResponseEntity<String> setLimit(@RequestParam double amount) {
        if (amount <= 0) {
            return ResponseEntity.badRequest().body("Limit must be greater than 0");
        }
        expenseService.setLimit(amount);
        return ResponseEntity.ok("Limit set to " + amount);
    }

    @GetMapping("/alert")
    public String getAlert() {
        return expenseService.checkLimit();
    }
}