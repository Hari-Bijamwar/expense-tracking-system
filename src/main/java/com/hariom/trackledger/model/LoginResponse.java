package com.hariom.trackledger.model;

public class LoginResponse {

    private String status;
    private String role;
    
    

    public LoginResponse() {
		
	}

	public LoginResponse(String status, String role) {
        this.status = status;
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public String getRole() {
        return role;
    }
}

