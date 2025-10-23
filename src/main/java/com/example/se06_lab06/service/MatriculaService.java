package com.example.se06_lab06.service;


import com.example.se06_lab06.model.entities.Matricula;
import java.util.List;

public interface MatriculaService {
    void registrar(Matricula m);
    Matricula buscar(int id);
    List<Matricula> listar();
    void actualizar(Matricula m);
    void eliminar(int id);
}
