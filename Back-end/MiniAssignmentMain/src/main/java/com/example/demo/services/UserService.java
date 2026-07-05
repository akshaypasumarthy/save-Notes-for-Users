package com.example.demo.services;

import java.util.List;
import com.example.demo.entities.*;

public interface UserService {
	
	public List<Users> getAllUsers();
	
	public Users getUser(long id);
	
	public Users addUser(Users users);
	
	public java.util.Map<String, String> LoginUser(Users user);
	
}
