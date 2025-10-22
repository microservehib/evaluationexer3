package org.example.beans;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "homme")
public class Homme extends Personne {

    // Constructeur par défaut obligatoire pour JPA
    public Homme() {
    }

    public Homme(String nom, String prenom) {
        super(nom, prenom);
    }

    @Override
    public Long getId() {
        return super.getId();
    }

    @Override
    public String getNom() {
        return super.getNom();
    }

    @Override
    public String getPrenom() {
        return super.getPrenom();
    }

}
