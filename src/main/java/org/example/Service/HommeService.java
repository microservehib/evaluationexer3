package org.example.Service;

import org.example.beans.Homme;
import org.example.beans.Mariage;
import org.example.dao.IDao;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

import java.util.Date;
import java.util.List;

public class HommeService implements IDao<Homme> {

    @Override
    public boolean create(Homme o) {
        return false; // implement your logic
    }

    @Override
    public boolean update(Homme o) {
        return false;
    }

    @Override
    public boolean delete(Homme o) {
        return false;
    }

    @Override
    public Homme getById(Long id) {
        return null;
    }



    @Override
    public List<Homme> getAll() {
        return null;
    }

    // Your additional methods
    public List<Mariage> getEpousesEntreDates(Homme homme, Date start, Date end) {
        return null;
    }

    public List<Mariage> getMariagesDetails(Long hommeId) {
        return null;
    }

    public Long countHommesMariés4Femmes(Date start, Date end) {
        return null;
    }
    public Homme getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Homme h = session.get(Homme.class, (long) id); // or session.get(Homme.class, id) if id is Long
        session.close();
        return h;
    }

}
