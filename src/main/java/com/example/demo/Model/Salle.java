package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Salle {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String nom;
	    private Integer capacite;
	    private String emplacement;
	    private String equipements;
	    
		public Salle() {
			super();
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getNom() {
			return nom;
		}
		public void setNom(String nom) {
			this.nom = nom;
		}
		public Integer getCapacite() {
			return capacite;
		}
		public void setCapacite(Integer capacite) {
			this.capacite = capacite;
		}
		public String getEmplacement() {
			return emplacement;
		}
		public void setEmplacement(String emplacement) {
			this.emplacement = emplacement;
		}
		public String getEquipements() {
			return equipements;
		}
		public void setEquipements(String equipements) {
			this.equipements = equipements;
		}
}
