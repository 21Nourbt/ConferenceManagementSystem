package com.example.demo.Services;

import java.util.List;
import java.util.stream.Collectors;

import com.example.demo.Model.Inscription;
import com.example.demo.Model.User;
import com.example.demo.Repository.InscriptionRepository;

public class InscriptionService {
	private final InscriptionRepository inscRepo;
	 public InscriptionService(InscriptionRepository inscRepo ) {
		 super();
		 this. inscRepo= inscRepo;
		 }
	 public List<User> getUsersByConferenceId(Long conferenceId) {
	        List<Inscription> inscriptions = inscRepo.findByConferenceId(conferenceId);
	        return inscriptions.stream()
	                           .map(Inscription::getUtilisateur)
	                           .collect(Collectors.toList());
	

}}
