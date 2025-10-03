package com.enigmacamp.jpalab.dao;

import java.util.List;

public interface BaseDAO<T, ID> {
    void create(T t);
    void update(T t);
    void delete(ID id);
    T getByID(ID id);
    List<T> getAll();
}
