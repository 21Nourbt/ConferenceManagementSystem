package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Conference;
import com.example.demo.Model.User;
import com.example.demo.Services.conferenceService;

@RestController
@RequestMapping(path = "RestApi/Conference")
public class conferenceController {
	private final conferenceService confservice;
	public conferenceController(conferenceService confservice) {
		super();
		this.confservice=confservice;
	}
	@GetMapping("{id}")
    public ResponseEntity<Conference> getConferenceById(@PathVariable Long id) {
        return confservice.getConferenceById(id)
                .map(conference -> ResponseEntity.ok(conference)) 
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(null)); 
    }
	@GetMapping
	public ResponseEntity<List<Conference>> getAllConferences() {
	    List<Conference> users = confservice.getallConference();
	    if (users.isEmpty()) {
	        return ResponseEntity.noContent().build(); // HTTP 204 if no users found
	    }
	    return ResponseEntity.ok(users); // HTTP 200 with user list
	}
	@PostMapping
    public ResponseEntity<Conference> addConférence(@RequestBody Conference conference) {
        Conference createdConférence = confservice.addConférence(conference);
        return new ResponseEntity<>(createdConférence, HttpStatus.CREATED);
    }
	
	 @PutMapping("/{id}")
	    public ResponseEntity<?> updateConference(@PathVariable Long id, @RequestBody Conference updatedConference) {
	        List<Conference> allConferences = confservice.updateConférence(id, updatedConference);
	        return ResponseEntity.ok(allConferences);
	    }

}
