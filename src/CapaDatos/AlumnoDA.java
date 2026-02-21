package CapaDatos;

import Modelo.Alumno;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author tonyM
 */
public class AlumnoDA implements IPersona<Alumno> {

    Connection cn = new ConnectionDB().getConn();

    @Override
    public boolean Agregar(Alumno obj) {
        boolean band = false;

        try {
            // IMPORTANTE: el orden debe coincidir con las columnas de la tabla alumno
            String sql = "INSERT INTO alumno VALUES (?,?,?,?,?,?,?,?)";
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, obj.getCedula());
            ps.setString(2, obj.getNombre());
            ps.setString(3, obj.getApellido1());
            ps.setString(4, obj.getApellido2());
            ps.setString(5, obj.getFechaNa());
            ps.setString(6, obj.getCorreo());
            ps.setInt(7, obj.getTipoP());
            ps.setString(8, obj.getCarnetEstudiante());

            if (ps.executeUpdate() > 0) {
                band = true;
            }
        } catch (Exception e) {
            System.out.println("Error al insertar Alumno " + e.getMessage());
        }

        return band;
    }

    @Override
    public boolean Actualizar(Alumno obj) {
        boolean band = false;

        try {
            String sql = "UPDATE alumno SET nombre=?, apellido1=?, apellido2=?, fecha_na=?, correo=?, tipo_p=?, carnet_estudiante=? WHERE cedula=?";
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, obj.getNombre());
            ps.setString(2, obj.getApellido1());
            ps.setString(3, obj.getApellido2());
            ps.setString(4, obj.getFechaNa());
            ps.setString(5, obj.getCorreo());
            ps.setInt(6, obj.getTipoP());
            ps.setString(7, obj.getCarnetEstudiante());
            ps.setString(8, obj.getCedula());

            if (ps.executeUpdate() > 0) {
                band = true;
            }
        } catch (Exception e) {
            System.out.println("Error al actualizar Alumno " + e.getMessage());
        }

        return band;
    }

    @Override
    public boolean Eliminar(String codigo) {
        boolean band = false;

        try {
            String sql = "DELETE FROM alumno WHERE cedula=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, codigo);

            if (ps.executeUpdate() > 0) {
                band = true;
            }
        } catch (Exception e) {
            System.out.println("Error al eliminar Alumno " + e.getMessage());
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
        mdl.addColumn("Carnet");

        try {
            String sql = "SELECT * FROM alumno";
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
                    rst.getString("carnet_estudiante")
                };
                mdl.addRow(data);
            }
        } catch (Exception e) {
            System.out.println("Error al traer la lista de alumnos " + e.getMessage());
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
        mdl.addColumn("Carnet");

        try {
            String sql = "SELECT * FROM alumno WHERE cedula=?";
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
                    rst.getString("carnet_estudiante")
                };
                mdl.addRow(data);
            }
        } catch (Exception e) {
            System.out.println("Error al traer la lista de alumnos " + e.getMessage());
        }

        return mdl;
    }
}