package com.codeur.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.codeur.model.User;
import com.codeur.service.UserService;

@RestController
public class UserRestController {
	@Autowired
	private UserService service;

	@PostMapping("/register")
	public ResponseEntity<?> registerUser(@RequestBody User user) {
		service.registerUser(user);
		return ResponseEntity.status(HttpStatus.OK).body("Registered Succefull...!");
	}

	@PostMapping("/login")
	public ResponseEntity<String> loginCheck(@RequestBody User user) {
		return service.checkAuthentication(user);
	}

	@GetMapping("/dashboard")
	public String dashBoard() {

		return "dashboard...!";
	}
}
