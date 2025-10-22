package org.example.Service;

import org.example.beans.Femme;
import org.example.beans.Homme;
import org.example.dao.IDao;

import java.util.Date;
import java.util.List;

public class FemmeService implements IDao<Femme> {

    @Override
    public boolean create(Femme o) {
        return false; // implement your logic
    }

    @Override
    public boolean update(Femme o) {
        return false;
    }

    @Override
    public boolean delete(Femme o) {
        return false;
    }

    @Override
    public Femme getById(Long id) {
        return null;
    }

    @Override
    public Homme getById(int id) {
        return null;
    }

    @Override
    public List<Femme> getAll() {
        return null;
    }

    // Example additional methods you need to implement:

    // Return number of children of a woman between two dates
    public Long getNombreEnfantsEntreDates(Femme femme, Date start, Date end) {
        return null;
    }

    // Return women married at least twice
    public List<Femme> getFemmesMarieesDeuxFoisOuPlus() {
        return null;
    }

}
