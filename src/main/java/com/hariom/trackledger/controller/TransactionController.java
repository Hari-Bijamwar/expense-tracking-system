package com.hariom.trackledger.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hariom.trackledger.model.Transaction;
import com.hariom.trackledger.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

	TransactionService service;
	
	
	public TransactionController(TransactionService service) {

		this.service = service;
	}


	@PostMapping("/add")
	public Transaction saveTransaction(@RequestBody Transaction txn)
	{
		
		System.out.println("Controller hit: " + txn.getTitle());
		return service.save(txn);
	}
	
	@GetMapping("/user/{username}")
	public List<Transaction> getAllTransactions(@PathVariable String username)
	{
		System.out.println("controller getting transactions");
		return service.get(username);
		
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<Void> deleteTransaction(@PathVariable int id)
	{
		System.out.println("controller delete transaction");
		service.delete(id);		
		return ResponseEntity.noContent().build();
	}
	
	@PutMapping("/{id}")
	public Transaction updateTransaction(
	        @PathVariable int id,
	        @RequestBody Transaction tr)
	{
	    System.out.println("Controller update transaction");
	    return service.update(id, tr);
	}

	
	
	
}
