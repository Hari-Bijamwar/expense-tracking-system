package com.hariom.trackledger.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.hariom.trackledger.model.AdminTransactionDTO;
import com.hariom.trackledger.model.AdminUserDTO;
import com.hariom.trackledger.model.Transaction;
import com.hariom.trackledger.model.User;
import com.hariom.trackledger.repository.TransactionRepository;
import com.hariom.trackledger.repository.UserRepository;

import jakarta.transaction.Transactional;
@Service
public class AdminService {
	TransactionRepository repository;
	UserRepository userRepository;
	public AdminService(TransactionRepository repository,UserRepository userRepository) {
		this.repository=repository;
		this.userRepository=userRepository;
	}
	
	
	
	
	public List<AdminTransactionDTO> getAllTransactions()
	{
		List<Transaction> transactions = repository.findAll();
		List<AdminTransactionDTO> adminTransactionDTOs=new ArrayList<AdminTransactionDTO>();
		for(Transaction t:transactions)
		{
			User user=userRepository.findById(t.getUserId())
					.orElseThrow(() -> new RuntimeException("User not found"));
			AdminTransactionDTO adminTransactionDTO=new AdminTransactionDTO();
			adminTransactionDTO.setAmount(t.getAmount());
			adminTransactionDTO.setCategory(t.getCategory());
			adminTransactionDTO.setId(t.getId());
			adminTransactionDTO.setTitle(t.getTitle());
			adminTransactionDTO.setUsername(user.getUsername());
			adminTransactionDTO.setDate(t.getDate().toString());
			
			adminTransactionDTOs.add(adminTransactionDTO);
		}
		return adminTransactionDTOs;
	}
	
	
	@Transactional
	public void delete(int id)
	{
		System.out.println("inside transaction service delete");
	    if (!repository.existsById(id)) {
	        throw new RuntimeException("Transaction not found");
	    }
		 repository.deleteById(id);
	}
	
	public List<AdminUserDTO> getAllUsers() {

	    List<User> users = userRepository.findAll();
	    List<AdminUserDTO> dtoList = new ArrayList<>();

	    for (User u : users) {
	        AdminUserDTO dto = new AdminUserDTO();
	        dto.setId(u.getId());
	        dto.setUsername(u.getUsername());
	        dto.setEmail(u.getEmail());
	        dto.setRole(u.getRole());

	        dtoList.add(dto);
	    }
	    return dtoList;
	}


}
