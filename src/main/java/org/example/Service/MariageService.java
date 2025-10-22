package org.example.Service;

import org.example.beans.Homme;
import org.example.beans.Mariage;
import org.example.dao.IDao;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

import org.hibernate.query.Query;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.stream.Collectors;

public class MariageService implements IDao<Mariage> {

    @Override
    public boolean create(Mariage o) {
        return false; // implement your logic
    }

    @Override
    public boolean update(Mariage o) {
        return false;
    }

    @Override
    public boolean delete(Mariage o) {
        return false;
    }

    @Override
    public Mariage getById(Long id) {
        return null;
    }

    @Override
    public Homme getById(int id) {
        return null;
    }

    @Override
    public List<Mariage> getAll() {
        return null;
    }

    // Example additional methods you might need:

    // Return marriages of a specific homme
    public List<Mariage> getMariagesDunHomme(Long hommeId) {
        return null;
    }

    // Return ongoing marriages
    public List<Mariage> getMariagesEnCours() {
        return null;
    }

    // Return marriages ended
    public List<Mariage> getMariagesEchoues() {
        return null;
    }

    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    // Récupérer tous les mariages d'un homme
    public List<Mariage> getMariages(Homme homme) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Mariage> query = session.createQuery(
                "from Mariage m where m.mari = :h", Mariage.class);
        query.setParameter("h", homme);
        List<Mariage> mariages = query.list();
        session.close();
        return mariages;
    }

    // Affichage formaté
    public void afficherMariages(Homme homme) {
        if (homme == null) {
            System.out.println("Aucun mariage à afficher : l'homme est null.");
            return;
        }
        List<Mariage> mariages = getMariages(homme);

        List<Mariage> enCours = mariages.stream()
                .filter(m -> m.getDateFin() == null)
                .collect(Collectors.toList());

        List<Mariage> echoues = mariages.stream()
                .filter(m -> m.getDateFin() != null)
                .collect(Collectors.toList());

        System.out.println("Nom : " + homme.getNom());
        System.out.println("Mariages En Cours :");
        int i = 1;
        for (Mariage m : enCours) {
            System.out.printf("%d. Femme : %s   Date Début : %s    Nbr Enfants : %d%n",
                    i,
                    m.getFemme().getNom(),
                    sdf.format(m.getDateDebut()),
                    m.getNbrEnfants());
            i++;
        }

        System.out.println("\nMariages échoués :");
        i = 1;
        for (Mariage m : echoues) {
            System.out.printf("%d. Femme : %s  Date Début : %s    Date Fin : %s    Nbr Enfants : %d%n",
                    i,
                    m.getFemme().getNom(),
                    sdf.format(m.getDateDebut()),
                    sdf.format(m.getDateFin()),
                    m.getNbrEnfants());
            i++;
        }
    }
}