package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.entities.*;
import com.example.demo.services.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class HomeController {

	@Autowired
	private UserService userService;

	@Autowired
	private MessagesService messagesService;

	// users login controllers

	@GetMapping("/users")
	public List<Users> getAllUsers() {
		return userService.getAllUsers();
	}

	@GetMapping("/users/{id}")
	public Users getUser(@PathVariable String id) {
		System.out.println(id);
		return userService.getUser(Long.parseLong(id));
	}

	@PostMapping(path = "/users", consumes = "application/json")
	public java.util.Map<String, String> postUsers(@RequestBody Users users) {
		Map<String, String> res = new HashMap<>();
		System.out.println(users);
		Users data = this.userService.addUser(users);
		   if (data.getEmail() == null) {
		        res.put("message", "RegisterFailed");
		    } else {
		        res.put("message", "RegisterSuccess");
		    }
		   return res;
	}

	@PostMapping(path = "/user", consumes = "application/json")
	public java.util.Map<String, String> LoginUser(@RequestBody Users user, HttpServletRequest request) {
		HttpSession session = request.getSession();
		session.setAttribute("loggedInUserId", user.getId());

		return userService.LoginUser(user);
	}

	// MESSAGES CONTROLLERS
	@GetMapping("/messages")
	public List<Messages> getAllMessages() {
		return this.messagesService.getAllMessages();

	}

	@PostMapping("/messages")
	public Messages AddNote(@RequestBody Messages message) {
		
		long loggedInUserId = message.getLoggedInId();
		return (Messages) this.messagesService.AddNote(message, loggedInUserId);
	}

	@PostMapping("/messages10")
	public List<Messages> get10Messages(@RequestBody Messages message) {
		long loggedInUserId = message.getLoggedInId();
		return this.messagesService.get10Messages(loggedInUserId);
	}

	@DeleteMapping("/messages/{id}")
	public java.util.Map<String, String> deleteMessages(@PathVariable("id") long id) {
		return this.messagesService.deleteMessages(id);

	}
}
