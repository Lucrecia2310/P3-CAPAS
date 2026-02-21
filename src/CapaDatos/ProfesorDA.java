package CapaDatos;

import Modelo.Profesor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Clase encargada del acceso a datos para la entidad Profesor.
 * Implementa las operaciones básicas definidas en la interfaz IPersona.
 * 
 * @author lucrecia
 */
public class ProfesorDA implements IPersona<Profesor> {

    Connection cn = new ConnectionDB().getConn();

    @Override
    public boolean Agregar(Profesor obj) {
        boolean band = false;

        try {
            String sql = "INSERT INTO profesor VALUES (?,?,?,?,?,?,?,?)";
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, obj.getCedula());
            ps.setString(2, obj.getNombre());
            ps.setString(3, obj.getApellido1());
            ps.setString(4, obj.getApellido2());
            ps.setString(5, obj.getFechaNa());
            ps.setString(6, obj.getCorreo());
            ps.setInt(7, obj.getTipoP());
            ps.setString(8, obj.getCodigoProfesor());

            if (ps.executeUpdate() > 0) {
                band = true;
            }

        } catch (Exception e) {
            System.out.println("Error al insertar Profesor: " + e.getMessage());
        }

        return band;
    }

    @Override
    public boolean Actualizar(Profesor obj) {
        boolean band = false;

        try {
            String sql = "UPDATE profesor SET nombre=?, apellido1=?, apellido2=?, fecha_na=?, correo=?, tipo_p=?, codigo_profesor=? WHERE cedula=?";
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, obj.getNombre());
            ps.setString(2, obj.getApellido1());
            ps.setString(3, obj.getApellido2());
            ps.setString(4, obj.getFechaNa());
            ps.setString(5, obj.getCorreo());
            ps.setInt(6, obj.getTipoP());
            ps.setString(7, obj.getCodigoProfesor());
            ps.setString(8, obj.getCedula());

            if (ps.executeUpdate() > 0) {
                band = true;
            }

        } catch (Exception e) {
            System.out.println("Error al actualizar Profesor: " + e.getMessage());
        }

        return band;
    }

    @Override
    public boolean Eliminar(String codigo) {
        boolean band = false;

        try {
            String sql = "DELETE FROM profesor WHERE cedula=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, codigo);

            if (ps.executeUpdate() > 0) {
                band = true;
            }

        } catch (Exception e) {
            System.out.println("Error al eliminar Profesor: " + e.getMessage());
        }

        return band;
    }

    @Override
    public DefaultTableModel Lista() {

        DefaultTableModel mdl = new DefaultTableModel();
        mdl.addColumn("Cedula");
        mdl.addColumn("Nombre");
        mdl.addColumn("Apellido1");
        mdl.addColumn("Apellido2");
        mdl.addColumn("FechaN");
        mdl.addColumn("Correo");
        mdl.addColumn("Tipo");
        mdl.addColumn("CodigoProfesor");

        try {
            String sql = "SELECT * FROM profesor";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rst = ps.executeQuery();

            while (rst.next()) {
                Object data[] = {
                    rst.getString("cedula"),
                    rst.getString("nombre"),
                    rst.getString("apellido1"),
                    rst.getString("apellido2"),
                    rst.getString("fecha_na"),
                    rst.getString("correo"),
                    rst.getInt("tipo_p"),
                    rst.getString("codigo_profesor")
                };

                mdl.addRow(data);
            }

        } catch (Exception e) {
            System.out.println("Error al listar profesores: " + e.getMessage());
        }

        return mdl;
    }

    @Override
    public DefaultTableModel Person(String codigo) {

        DefaultTableModel mdl = new DefaultTableModel();
        mdl.addColumn("Cedula");
        mdl.addColumn("Nombre");
        mdl.addColumn("Apellido1");
        mdl.addColumn("Apellido2");
        mdl.addColumn("FechaN");
        mdl.addColumn("Correo");
        mdl.addColumn("Tipo");
        mdl.addColumn("CodigoProfesor");

        try {
            String sql = "SELECT * FROM profesor WHERE cedula=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, codigo);

            ResultSet rst = ps.executeQuery();

            while (rst.next()) {
                Object data[] = {
                    rst.getString("cedula"),
                    rst.getString("nombre"),
                    rst.getString("apellido1"),
                    rst.getString("apellido2"),
                    rst.getString("fecha_na"),
                    rst.getString("correo"),
                    rst.getInt("tipo_p"),
                    rst.getString("codigo_profesor")
                };

                mdl.addRow(data);
            }

        } catch (Exception e) {
            System.out.println("Error al buscar profesor: " + e.getMessage());
        }

        return mdl;
    }
}