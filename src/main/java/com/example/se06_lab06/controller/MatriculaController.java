package com.example.se06_lab06.controller;


import com.example.se06_lab06.model.entities.Matricula;
import com.example.se06_lab06.service.MatriculaService;
import com.example.se06_lab06.service.impl.MatriculaServiceImpl;

import java.util.Date;

public class MatriculaController {
    public static void main(String[] args) {
        MatriculaService service = new MatriculaServiceImpl();

        Matricula m = new Matricula(0, 1, 1, new Date(), "activo");
        service.registrar(m);

        service.listar().forEach(mat ->
                System.out.println(mat.getIdMatricula() + " - " + mat.getEstado())
        );
    }
}
