package org.example.beans;

import javax.persistence.Entity;
import javax.persistence.*;
import java.util.Date;
@Entity
public class Mariage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Temporal(TemporalType.DATE)
    private Date dateDebut ;
    @Temporal(TemporalType.DATE)
    private Date dateFin ;
    private int nbrEnfants ;
    @ManyToOne
    private Homme mari;

    @ManyToOne
    private Femme femme;

    public Mariage(Date dateDebut, Date dateFin, int nbrEnfant, Homme mari, Femme femme) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nbrEnfants = nbrEnfant;
        this.mari = mari;
        this.femme = femme;
    }

    public Mariage() {

    }



    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }



    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public int getNbrEnfant() {
        return nbrEnfants;
    }

    public void setNbrEnfant(int nbrEnfant) {
        this.nbrEnfants = nbrEnfant;
    }

    public Homme getMari() {
        return mari;
    }

    public void setMari(Homme mari) {
        this.mari = mari;
    }



    public void setFemme(Femme femme) {
        this.femme = femme;
    }
    public Femme getFemme() { return femme; }
    public Date getDateDebut() { return dateDebut; }
    public Date getDateFin() { return dateFin; }
    public int getNbrEnfants() { return nbrEnfants;}


}
