package com.hariom.trackledger.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hariom.trackledger.model.AdminTransactionDTO;
import com.hariom.trackledger.model.AdminUserDTO;
import com.hariom.trackledger.model.Transaction;
import com.hariom.trackledger.service.AdminService;
import com.hariom.trackledger.service.TransactionService;

@RestController
@RequestMapping("/admin")
public class AdminController {
	
	private AdminService adminService;
	private TransactionService transactionService;
	public AdminController(AdminService adminService,TransactionService transactionService) {
		this.adminService=adminService;
		this.transactionService=transactionService;
		
	}

	
	
	
	
	@GetMapping("/transactions")
	public List<AdminTransactionDTO> fetchAllTransactions()
	{
		return adminService.getAllTransactions();
		
	}
	
	@DeleteMapping("/transactions/{id}")
	public ResponseEntity<Void> adminDeleteTransaction(@PathVariable Integer id) {
		
		System.out.println("inside admin delete");
	    adminService.delete(id);
	    return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/users")
	public List<AdminUserDTO> fetchAllUsers() {
	    return adminService.getAllUsers();
	}


}
