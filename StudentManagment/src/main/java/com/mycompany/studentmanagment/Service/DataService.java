 package com.mycompany.studentmanagment.service;

import java.util.List;

public interface DataService<T> {
    void add(T item) throws Exception;
    void update(T item) throws Exception;
    void delete(int id) throws Exception;
    T getById(int id) throws Exception;
    List<T> getAll() throws Exception;
}