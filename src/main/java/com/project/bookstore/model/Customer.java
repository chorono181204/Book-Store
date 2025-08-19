package com.project.bookstore.model;

public class Customer {
	private int customerId;
	private String name;
	private String email;
	private String phone;
	private int accountId;

	public Customer() {
	}

	public Customer(int customerId, String name, String email, String phone, int accountId) {
		this.customerId = customerId;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.accountId = accountId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public int getAccountId() {
		return accountId;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}
}
