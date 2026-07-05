package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Users")
public class Users {
	@Id
	private long id;
	private String email;
	private String firstname;
	private String password;
	private String lastname;
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public Users(long id, String email, String firstname, String password, String lastname) {
		super();
		this.id = id;
		this.email = email;
		this.firstname = firstname;
		this.password = password;
		this.lastname = lastname;
	}
	@Override
	public String toString() {
		return "Users [id=" + id + ", email=" + email + ", firstname=" + firstname + ", password=" + password
				+ ", lastname=" + lastname + "]";
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public Users() {
		super();
		
	}
	
	


}
