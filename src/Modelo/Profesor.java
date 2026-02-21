/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author tonyM
 */
public class Profesor extends Persona {

    private String _codigoProfesor;

    public Profesor(String _codigoProfesor, String _cedula, String _nombre, String _apellido1, String _apellido2,
                    String _fechaNa, String _correo, int _tipoP) {
        super(_cedula, _nombre, _apellido1, _apellido2, _fechaNa, _correo, _tipoP);
        this._codigoProfesor = _codigoProfesor;
    }

    public Profesor() {
        this._codigoProfesor = "";
    }

    public String getCodigoProfesor() {
        return _codigoProfesor;
    }

    public void setCodigoProfesor(String _codigoProfesor) {
        this._codigoProfesor = _codigoProfesor;
    }
}