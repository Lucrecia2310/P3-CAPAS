/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaDatos;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/*
 * @author tonyM
 */
public class ConnectionDB {

    private Connection con = null;

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "lucree2310"; // Colocar aquí su contraseña local
    private static final String URL =
            "jdbc:mysql://127.0.0.1:3306/bd_p3?useSSL=false&serverTimezone=America/Costa_Rica";

    // Carga del driver
    static {
        try {
            Class.forName(DRIVER);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Error al cargar el driver: " + e.getMessage(),
                    "Error de conexión",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método que retorna la conexión activa
    public Connection getConn() {
        try {
            con = DriverManager.getConnection(URL, USUARIO, PASSWORD);
        } catch (Exception e) {
            System.out.println("Error al conectarnos a la base de datos: " + e.getMessage());
            con = null;
        }
        return con;
    }
}