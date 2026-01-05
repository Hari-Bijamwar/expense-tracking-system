package com.hariom.trackledger.model;

public class AdminTransactionDTO {
	private Integer id;
    private String username;
    private String title;
    private String category;
    private Double amount;
    private String date;
	public AdminTransactionDTO() {
		
	}
	public AdminTransactionDTO(Integer id, String username, String title, String category, Double amount, String date) {
	
		this.id = id;
		this.username = username;
		this.title = title;
		this.category = category;
		this.amount = amount;
		this.date = date;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
    
    
}
