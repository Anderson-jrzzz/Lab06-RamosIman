package com.example.se06_lab06.dao;

import com.example.se06_lab06.model.entities.Matricula;

import java.util.List;

public interface MatriculaDao {
    void create(Matricula m);
    Matricula read(int id);
    List<Matricula> readAll();
    void update(Matricula m);
    void delete(int id);
}
