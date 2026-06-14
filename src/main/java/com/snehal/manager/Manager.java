package com.snehal.manager;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.stereotype.Component;
@Entity
@Table(name="manager")
@Component
public class Manager {
	@Id
	private String email ;
	private String password;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "manager [email=" + email + ", password=" + password + "]";
	}

	public Manager() {
		super();
		// TODO Auto-generated constructor stub
	}

}
