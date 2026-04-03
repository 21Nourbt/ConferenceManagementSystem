package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.Model.Conference;


public interface ConferanceRepository extends JpaRepository<Conference , Long> {
	
	
}
