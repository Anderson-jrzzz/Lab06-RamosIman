package com.example.se06_lab06.controller;


import com.example.se06_lab06.model.entities.Matricula;
import com.example.se06_lab06.service.MatriculaService;
import com.example.se06_lab06.service.impl.MatriculaServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/matriculas")
public class MatriculaServlet extends HttpServlet {

    private MatriculaService service = new MatriculaServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<h1>Listado de Matrículas</h1>");
            for (Matricula m : service.listar()) {
                out.println("<p>ID: " + m.getIdMatricula() + " - Estado: " + m.getEstado() + "</p>");
            }
        }
    }
}
