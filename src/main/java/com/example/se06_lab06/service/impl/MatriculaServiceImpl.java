package com.example.se06_lab06.service.impl;

import com.example.se06_lab06.dao.MatriculaDao;
import com.example.se06_lab06.dao.impl.MatriculaDaoImpl;
import com.example.se06_lab06.model.entities.Matricula;
import com.example.se06_lab06.service.MatriculaService;

import java.util.List;

public class MatriculaServiceImpl implements MatriculaService {

    private MatriculaDao dao = new MatriculaDaoImpl();

    @Override
    public void registrar(Matricula m) { dao.create(m); }

    @Override
    public Matricula buscar(int id) { return dao.read(id); }

    @Override
    public List<Matricula> listar() { return dao.readAll(); }

    @Override
    public void actualizar(Matricula m) { dao.update(m); }

    @Override
    public void eliminar(int id) { dao.delete(id); }
}

