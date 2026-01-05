package com.hariom.trackledger.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.hariom.trackledger.repository.*;
import com.hariom.trackledger.model.Transaction;
import com.hariom.trackledger.model.User;

@Service
public class TransactionService {

	TransactionRepository repository;
	UserRepository repository2;

	
	public TransactionService(TransactionRepository repository,UserRepository repository2) {
		this.repository=repository;
		this.repository2=repository2;
	}
	
	public Transaction save(Transaction txn)
	{
		
		 System.out.println("Service hit");
		    System.out.println("Username: " + txn.getUsername());
		    System.out.println("Amount: " + txn.getAmount());
		if (txn.getAmount() == null || txn.getAmount() <= 0) {
		    throw new RuntimeException("Invalid amount");
		}

		
		
		 if (txn.getDate() == null) 
		 {
	           txn.setDate(java.time.LocalDate.now());
	     }
		
		 Optional<User> optionalUser = repository2.findByUsername(txn.getUsername());

		 if (optionalUser.isEmpty()) {
		     throw new RuntimeException("User not found");
		 }

		 User user = optionalUser.get();
		txn.setUserId(user.getId());

		 
		return repository.save(txn);
	}
	
	
	public List<Transaction> get(String username)
	{
		Optional<User> optionalUser=	repository2.findByUsername(username);
		
		if(optionalUser.isEmpty())
		{
			 throw new RuntimeException("User not found");
		}
		User user=optionalUser.get();
		
		 return repository.findByUserIdOrderByDateDesc(user.getId());
		
	}
	
	public void delete(int id)
	{
		System.out.println("inside transaction service delete");
	    if (!repository.existsById(id)) {
	        throw new RuntimeException("Transaction not found");
	    }
		 repository.deleteById(id);
	}
	
	public Transaction update(int id,Transaction txn)
	{

		 System.out.println("Service hit");
		    System.out.println("Username: " + txn.getUsername());
		    System.out.println("Amount: " + txn.getAmount());
		if (txn.getAmount() == null || txn.getAmount() <= 0) {
		    throw new RuntimeException("Invalid amount");
		}
		
		 if (txn.getDate() == null) 
		 {
	           txn.setDate(java.time.LocalDate.now());
	     }
		Transaction existing=repository.findById(id).get();
		   existing.setTitle(txn.getTitle());
		    existing.setCategory(txn.getCategory());
		    existing.setNote(txn.getNote());
		    existing.setAmount(txn.getAmount());
		    existing.setDate(txn.getDate());
		    return repository.save(existing);
		
	}
}
