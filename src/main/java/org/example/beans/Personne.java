package org.example.beans;

import javax.persistence.Entity;
import javax.persistence.*;
import javax.persistence.Inheritance;
import java.util.Date;
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Personne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;
    protected  String nom;
    protected  String prenom;
    protected  String telephone;
    protected  String adresse;
    @Temporal(TemporalType.DATE)

    protected Date dateNaissance;

    public Personne(String nom, String prenom) {
    }

    public Personne() {

    }

    protected Long getId() {
        return id;
    }

    protected String getNom() {
        return nom;
    }

    protected String getPrenom() {
        return prenom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public Date getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }
}
