package com.example.model.joined;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "developpeurs")
public class Developpeur extends Employe {

    private String langage;
    private String specialite;
    private Integer anneeExperience;

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private Manager manager;


    // Constructeur par défaut requis par JPA
    public Developpeur() {
    }

    public Developpeur(String nom, String prenom, String email, LocalDate dateEmbauche,
                       String langage, String specialite, Integer anneeExperience) {
        super(nom, prenom, email, dateEmbauche);
        this.langage = langage;
        this.specialite = specialite;
        this.anneeExperience = anneeExperience;
    }

    // Getters et Setters
    public String getLangage() {
        return langage;
    }

    public void setLangage(String langage) {
        this.langage = langage;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public Integer getAnneeExperience() {
        return anneeExperience;
    }

    public void setAnneeExperience(Integer anneeExperience) {
        this.anneeExperience = anneeExperience;
    }

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    @Override
    public String toString() {
        return "Developpeur{" +
                "id=" + getId() +
                ", nom='" + getNom() + '\'' +
                ", prenom='" + getPrenom() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", dateEmbauche=" + getDateEmbauche() +
                ", langage='" + langage + '\'' +
                ", specialite='" + specialite + '\'' +
                ", anneeExperience=" + anneeExperience +
                '}';
    }
    @Override
    public double calculerValeur() {
        return anneeExperience * 1000;
    }

}