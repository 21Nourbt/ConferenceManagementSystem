package com.example.demo.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.Model.User;
import com.example.demo.Repository.UserRepository;

@Service

public class UserService {
	private final UserRepository userRepo;
	 public UserService(UserRepository  userRepo) {
		 super();
		 this. userRepo= userRepo;
		 }
	 public Optional<User> getUserbyId(Long id) {
	        return userRepo.findById(id);
	    }
	 public List<User> getAllUser(){
		 return userRepo.findAll();		 
	 }
	 

}
