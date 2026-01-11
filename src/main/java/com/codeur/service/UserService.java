package com.codeur.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.codeur.exception.UserExistException;
import com.codeur.model.User;
import com.codeur.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository repository;

	@Autowired
	private PasswordEncoder encoder;

	@Autowired
	private AuthenticationManager authenticationManager;

	public void registerUser(User user) {

		if (repository.existsByName(user.getName())) {
			throw new UserExistException("User already registerd..");
		}
		user.setPassword(encoder.encode(user.getPassword()));
		repository.save(user);
	}

	public ResponseEntity<String> checkAuthentication(User user) {

		UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(user.getName(),
				user.getPassword());
		try {
			Authentication authenticate = authenticationManager.authenticate(token);
			if (authenticate.isAuthenticated()) {
				return new ResponseEntity<String>("User is Authenticated | Logined succesfull..", HttpStatus.OK);
			}
		} catch (Exception e) {
			// write logger logic
		}

		return new ResponseEntity<String>("Invalid Credintials", HttpStatus.UNAUTHORIZED);

	}

}
