package com.example.se06_lab06.dao.impl;

import com.example.se06_lab06.dao.MatriculaDao;
import com.example.se06_lab06.model.entities.Matricula;
import com.example.se06_lab06.util.DBConn;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDaoImpl implements MatriculaDao {
    private Connection conn;

    public MatriculaDaoImpl() {
        try { conn = DBConn.getConnection(); } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public void create(Matricula m) {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Matricula(idAlumno, idPeriodo, fechaMatricula, estado) VALUES(?,?,?,?)")) {
            ps.setInt(1, m.getIdAlumno());
            ps.setInt(2, m.getIdPeriodo());
            ps.setDate(3, new java.sql.Date(m.getFechaMatricula().getTime()));
            ps.setString(4, m.getEstado());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public Matricula read(int id) {
        Matricula m = null;
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM Matricula WHERE idMatricula=?")) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                m = new Matricula(
                        rs.getInt("idMatricula"),
                        rs.getInt("idAlumno"),
                        rs.getInt("idPeriodo"),
                        rs.getDate("fechaMatricula"),
                        rs.getString("estado")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return m;
    }

    @Override
    public List<Matricula> readAll() {
        List<Matricula> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM Matricula")) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Matricula(
                        rs.getInt("idMatricula"),
                        rs.getInt("idAlumno"),
                        rs.getInt("idPeriodo"),
                        rs.getDate("fechaMatricula"),
                        rs.getString("estado")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void update(Matricula m) {
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE Matricula SET idAlumno=?, idPeriodo=?, fechaMatricula=?, estado=? WHERE idMatricula=?")) {
            ps.setInt(1, m.getIdAlumno());
            ps.setInt(2, m.getIdPeriodo());
            ps.setDate(3, new java.sql.Date(m.getFechaMatricula().getTime()));
            ps.setString(4, m.getEstado());
            ps.setInt(5, m.getIdMatricula());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override
    public void delete(int id) {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM Matricula WHERE idMatricula=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
