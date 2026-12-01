package com.github.kurb14.servletauth.dao;

import java.util.List;
import java.util.Optional;

public interface Dao<K, E>{

    Optional<E> findById(K id);

    List<E> findAll();

    E save(E entity);

    boolean delete(E entity);

    boolean deleteById(K id);
}
