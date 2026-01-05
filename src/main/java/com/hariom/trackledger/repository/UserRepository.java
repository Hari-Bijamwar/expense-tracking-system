package com.hariom.trackledger.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hariom.trackledger.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {

	
	boolean existsByUsername(String username);

    boolean existsByEmail(String email);
    
    Optional<User> findByUsername(String username);
}
