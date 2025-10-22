package org.example.beans;

import javax.persistence.Entity;

@Entity
public class Femme extends Personne {

    public Femme(String nom, String prenom) {
        super(nom, prenom);
    }

    public Femme() {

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
