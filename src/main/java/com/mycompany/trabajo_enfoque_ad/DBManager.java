
package com.mycompany.trabajo_enfoque_ad;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBManager {

    // Configuración de la base de datos 
    private static final String URL = "jdbc:mysql://localhost:3306/contratos";
    private static final String USER = "root";
    private static final String PASS = "";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver"; // Driver MySQL

    //Establece y devuelve una conexión a la base de datos.
     
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.err.println("ERROR: No se encuentra el driver JDBC.");
            throw new SQLException("Driver no encontrado", e);
        }
    }
     // Método para probar la conexión
    public static boolean probarConexion() {
        try {
            Connection conn = getConnection();
            conn.close();
            return true;
        } catch (SQLException e) {
            System.err.println("Error de conexión: " + e.getMessage());
            return false;
        }
    }
   
}
