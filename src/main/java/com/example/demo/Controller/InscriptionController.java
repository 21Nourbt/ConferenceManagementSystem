package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.User;
import com.example.demo.Services.InscriptionService;
import com.example.demo.Services.UserService;

@RestController
@RequestMapping(path = "RestApi/Inscription")
public class InscriptionController {
	private final InscriptionService inscservice;
	public InscriptionController(InscriptionService inscservice) {
		super();
		this.inscservice=inscservice;
	}
	  @GetMapping("/{conferenceId}/users")
	    public ResponseEntity<List<User>> getUsersByConferenceId(@PathVariable Long conferenceId) {
	        List<User> users = inscservice.getUsersByConferenceId(conferenceId);
	        if (users.isEmpty()) {
	            return ResponseEntity.noContent().build(); // HTTP 204 if no users found
	        }
	        return ResponseEntity.ok(users); // HTTP 200 with user list
	        
	    }


}
