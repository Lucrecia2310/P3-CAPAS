/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaLogica;

import CapaDatos.*;
import Modelo.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author lucrecia
 */
public class ProfesorLog {

    ProfesorDA PRD = new ProfesorDA();

    public void Agregar(String _codigoProfesor, String _cedula, String _nombre, String _apellido1, String _apellido2,
                        String _fechaNa, String _correo, int _tipoP) {

        if (PRD.Agregar(new Profesor(_codigoProfesor, _cedula, _nombre, _apellido1, _apellido2, _fechaNa, _correo, _tipoP))) {
            System.out.println("Dato Agregado");
        }
    }

    public void Actualizar(String _codigoProfesor, String _cedula, String _nombre, String _apellido1, String _apellido2,
                           String _fechaNa, String _correo, int _tipoP) {

        if (PRD.Actualizar(new Profesor(_codigoProfesor, _cedula, _nombre, _apellido1, _apellido2, _fechaNa, _correo, _tipoP))) {
            System.out.println("Dato Actualizado");
        }
    }

    public void Eliminar(String cedula) {
        if (PRD.Eliminar(cedula)) {
            System.out.println("Dato eliminado");
        }
    }

    public DefaultTableModel Lista() {
        return PRD.Lista();
    }

    public DefaultTableModel Person(String cedula) {
        return PRD.Person(cedula);
    }
}
