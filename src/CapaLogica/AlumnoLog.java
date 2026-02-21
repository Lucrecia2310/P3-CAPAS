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
 * @author tonyM
 */
public class AlumnoLog {
    
    AlumnoDA ALD = new AlumnoDA();
    
    public void Agregar(String _carnetEstudiante, String _cedula, String _nombre, String _apellido1, String _apellido2, String _fechaNa, String _correo, int _tipoP)
    {
        if (ALD.Agregar(new Alumno(_carnetEstudiante,_cedula, _nombre, _apellido1, _apellido2, _fechaNa , _correo, _tipoP))) {
            System.out.println("Dato Agregado");
        }
    }
    public void Actualizar(String _carnetEstudiante, String _cedula, String _nombre, String _apellido1, String _apellido2, String _fechaNa, String _correo, int _tipoP)
    {
        if (ALD.Actualizar(new Alumno(_carnetEstudiante,_cedula, _nombre, _apellido1, _apellido2, _fechaNa , _correo, _tipoP))) {
            System.out.println("Dato Agregado");
        }
    }
    
    public void Eliminar(String cedula)
    {
        if (ALD.Eliminar(cedula)) 
        {
            System.out.println("Dato eliminado");    
        }
    }
    
    public DefaultTableModel Lista()
    {
        return ALD.Lista();
    }
    
     public DefaultTableModel Person(String cedula)
    {
        return ALD.Person(cedula);
    }
}
