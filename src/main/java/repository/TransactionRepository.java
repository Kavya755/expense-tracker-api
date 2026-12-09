package com.kavya.expensetracker_api.repository;

import com.kavya.expensetracker_api.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}