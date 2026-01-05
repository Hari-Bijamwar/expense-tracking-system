package com.hariom.trackledger.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hariom.trackledger.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Integer> {

	public List<Transaction> findByUserId(Integer id);
	List<Transaction> findByUserIdOrderByDateDesc(Integer userId);

	
}
