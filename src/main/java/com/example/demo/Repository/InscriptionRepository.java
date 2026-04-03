package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.Inscription;
import com.example.demo.Model.User;

public interface InscriptionRepository extends JpaRepository<Inscription , Long> {
    List<Inscription> findByConferenceId(Long conferenceId);

	

}
