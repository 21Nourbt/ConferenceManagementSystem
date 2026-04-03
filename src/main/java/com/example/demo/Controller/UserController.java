package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.User;
import com.example.demo.Services.UserService;

@RestController
@RequestMapping(path = "RestApi/User")
public class UserController {
	private final UserService userservice;
	public UserController(UserService userservice) {
		super();
		this.userservice=userservice;
	}
	
	@GetMapping(value="{id}")
    public ResponseEntity<User> getUtilisateurById(@PathVariable Long id) {
		return userservice.getUserbyId(id)
				.map(utilisateur -> ResponseEntity.ok(utilisateur))  
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
	@GetMapping
	public ResponseEntity<List<User>> getAllUsers() {
	    List<User> users = userservice.getAllUser();
	    if (users.isEmpty()) {
	        return ResponseEntity.noContent().build(); // HTTP 204 if no users found
	    }
	    return ResponseEntity.ok(users); // HTTP 200 with user list
	}

	

}
