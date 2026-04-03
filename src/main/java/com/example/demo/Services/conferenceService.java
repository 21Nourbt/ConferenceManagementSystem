package com.example.demo.Services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.Model.Conference;
import com.example.demo.Model.Inscription;
import com.example.demo.Model.User;
import com.example.demo.Repository.ConferanceRepository;
import com.example.demo.Repository.InscriptionRepository;

@Service
public class conferenceService {
	private final ConferanceRepository confRepo;
	 public conferenceService(ConferanceRepository confRepo ) {
		 super();
		 this. confRepo= confRepo;
		 }
	  public Optional<Conference> getConferenceById(Long id) {
	        return confRepo.findById(id);
	    }
	  public List<Conference> getallConference(){
		  return confRepo.findAll();
	  }
	  public Conference addConférence(Conference conference) {
	        return confRepo.save(conference);
	    }
	  public List<Conference> updateConférence(Long id, Conference updatedConférence) {
	        if (confRepo.existsById(id)) {
	            updatedConférence.setId(id);
	            confRepo.save(updatedConférence);
	            return confRepo.findAll(); // Fetch and return the updated list of conferences
	        } else {
	            throw new IllegalArgumentException("Conférence not found with id: " + id);
	        }
	    }
}
