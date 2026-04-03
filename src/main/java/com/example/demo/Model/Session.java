package com.example.demo.Model;

import java.sql.Time;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Session {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String titre;
	    private Time heureDebut;
	    private Time heureFin;

	    @ManyToOne
	    @JoinColumn(name = "conference_id")
	    private Conference conference;

		public Session() {
			super();
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getTitre() {
			return titre;
		}

		public void setTitre(String titre) {
			this.titre = titre;
		}

		public Time getHeureDebut() {
			return heureDebut;
		}

		public void setHeureDebut(Time heureDebut) {
			this.heureDebut = heureDebut;
		}

		public Time getHeureFin() {
			return heureFin;
		}

		public void setHeureFin(Time heureFin) {
			this.heureFin = heureFin;
		}

		public Conference getConference() {
			return conference;
		}

		public void setConference(Conference conference) {
			this.conference = conference;
		}
	    
	    

}
