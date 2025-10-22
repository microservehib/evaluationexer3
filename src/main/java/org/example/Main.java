package org.example;

import org.example.Service.HommeService;
import org.example.Service.MariageService;
import org.example.beans.Femme;
import org.example.beans.Homme;
import org.example.beans.Mariage;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        Homme homme = new Homme();
        homme.setNom("SAFI");
        homme.setPrenom("SAID");
        session.save(homme); // Hibernate génère l'ID automatiquement
        Long hommeId = homme.getId(); // récupère l'ID généré

        // Current marriage
        Femme f1 = new Femme();
        f1.setNom("SALIMA RAMI");
        session.save(f1);

        Mariage m1 = new Mariage();
        m1.setMari(homme);
        m1.setFemme(f1);
        m1.setDateDebut(new Date());
        m1.setNbrEnfant(4);
        session.save(m1);

        // Second marriage (example ended)
        Femme f2 = new Femme();
        f2.setNom("NADIA BENI");
        session.save(f2);

        Mariage m2 = new Mariage();
        m2.setMari(homme);
        m2.setFemme(f2);
        m2.setDateDebut(new Date(123, 0, 1)); // 1 Jan 2023
        m2.setDateFin(new Date(124, 5, 15));  // 15 June 2024
        m2.setNbrEnfant(1);
        session.save(m2);

        // Third marriage (ended) with KARIMA ALAMI
        Femme f3 = new Femme();
        f3.setNom("KARIMA ALAMI");
        session.save(f3);

        Mariage m3 = new Mariage();
        m3.setMari(homme);
        m3.setFemme(f3);
        m3.setDateDebut(new Date(89, 8, 3)); // 3 Sept 1989
        m3.setDateFin(new Date(90, 8, 3));   // 3 Sept 1990
        m3.setNbrEnfant(0);
        session.save(m3);

        session.getTransaction().commit();
        session.close();

        HommeService hs = new HommeService();
        Homme safi = hs.getById(hommeId.intValue()); // récupère l'homme avec l'ID généré

        if (safi != null) {
            MariageService ms = new MariageService();
            ms.afficherMariages(safi);
        } else {
            System.out.println("Homme non trouvé !");
        }
    }
}
