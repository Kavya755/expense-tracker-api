package com.kavya.expensetracker_api.service;
import com.kavya.expensetracker_api.model.Transaction;
import com.kavya.expensetracker_api.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExpenseService {

    private final TransactionRepository repository;
    private double limit = 10000;

    public ExpenseService(TransactionRepository repository) {
        this.repository = repository;
    }

    public Transaction addTransaction(Transaction transaction) {
        transaction.setId(null);
        return repository.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }

    public boolean deleteTransaction(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    public double getTotalSpent() {
        double total = 0;
        for (Transaction t : repository.findAll()) {
            total += t.getAmount();
        }
        return total;
    }

    public Map<String, Double> getCategoryReport() {
        Map<String, Double> report = new HashMap<>();
        for (Transaction t : repository.findAll()) {
            report.put(t.getCategory(),
                    report.getOrDefault(t.getCategory(), 0.0) + t.getAmount());
        }
        return report;
    }

    public void setLimit(double limit) {
        this.limit = limit;
    }

    public String checkLimit() {
        double total = getTotalSpent();
        double percent = (total / limit) * 100;

        if (total >= limit) {
            return "LIMIT EXCEEDED! Spent " + total + " of " + limit;
        } else if (percent >= 80) {
            return "WARNING: You have used " + Math.round(percent) + "% of your limit";
        }
        return "OK: You have used " + Math.round(percent) + "% of your limit";
    }
}