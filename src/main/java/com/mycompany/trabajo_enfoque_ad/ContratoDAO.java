
package com.mycompany.trabajo_enfoque_ad;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContratoDAO {

    // Sentencia SQL para la creación de la tabla
    private static final String CREATE_TABLE_SQL = 
        "CREATE TABLE IF NOT EXISTS contratos (" +
        "nif VARCHAR(20) PRIMARY KEY," +
        " expediente VARCHAR(255)," +
        " fecha_adjudicacion VARCHAR(100)," +
        " importe DOUBLE," +
        " adjudicatario VARCHAR(255)," +
        " objeto TEXT," +
        " tipo_contrato VARCHAR(255)" +
        ")";

    /**
     * Crea la tabla 'contratos' en la base de datos.
     */
    public void crearTabla() throws SQLException {
        try (Connection conn = DBManager.getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.execute(CREATE_TABLE_SQL);
            System.out.println("Tabla 'contratos' creada correctamente");
        }
    }

    /**
     * Inserta un objeto Contrato en la BD.
     */
    public static void insertarContrato(Contrato contrato) throws SQLException {
        
        String insertSQL = "INSERT INTO contratos VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {

            pstmt.setString(1, contrato.getnif());
            pstmt.setString(2, contrato.getExpediente());
            pstmt.setString(3, contrato.getFechaAdjudicacion());
            pstmt.setDouble(4, contrato.getImporte());
            pstmt.setString(5, contrato.getAdjudicatario());
            pstmt.setString(6, contrato.getObjeto());
            pstmt.setString(7, contrato.getTipoContrato());
            
            pstmt.executeUpdate();
            
        }
    }
    
    /**
     * Obtiene todos los contratos de la BD.
     */
    public List<Contrato> obtenerTodosLosContratos() throws SQLException {
        List<Contrato> listaContratos = new ArrayList<>();
        String selectSQL = "SELECT * FROM contratos";
        
        try (Connection conn = DBManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(selectSQL)) {

            while (rs.next()) {
                // Mapear el ResultSet al objeto Contrato
                Contrato c = new Contrato(
                    rs.getString("nif"),
                    rs.getString("expediente"),
                    rs.getString("fecha_adjudicacion"),
                    rs.getDouble("importe"),
                    rs.getString("adjudicatario"),
                    rs.getString("objeto"),
                    rs.getString("tipo_contrato")
                );
                listaContratos.add(c);
            }
        }
        return listaContratos;
    }
}
