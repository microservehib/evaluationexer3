package org.example.dao;

import org.example.beans.Homme;

import java.util.List;

public interface IDao<T> {
    boolean create(T o);
    boolean update(T o);
    boolean delete(T o);
    T getById(Long id);

    Homme getById(int id);

    List<T> getAll();
}