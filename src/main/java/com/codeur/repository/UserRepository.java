package com.codeur.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codeur.model.User;

@Repository
public interface UserRepository  extends JpaRepository<User, Integer>{
	
	public User findByName(String name);
	public boolean existsByName(String name);
	//public boolean existsByNameAndPassword(String name ,String password);


}
