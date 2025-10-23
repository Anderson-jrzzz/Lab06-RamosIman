package com.example.se06_lab06.dao;

import com.example.se06_lab06.model.entities.DetalleMatricula;

import java.util.List;

public interface DetalleMatriculaDao {
    void create(DetalleMatricula d);
    List<DetalleMatricula> readByMatricula(int idMatricula);
}
