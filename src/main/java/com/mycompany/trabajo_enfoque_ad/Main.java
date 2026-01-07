
package com.mycompany.trabajo_enfoque_ad;

import java.io.InputStream;
import java.sql.SQLException;

public class Main {
    
    public static void main (String [] args){
        
        // 1. Probar conexión a BBDD
        if (!DBManager.probarConexion()) {
            System.err.println("No se pudo conectar a la base de datos");
            return;
        }
        
        InputStream inputStream = Main.class.getClassLoader().getResourceAsStream("contratos.xml");
        if (inputStream == null) {
            System.err.println("No se encontró contratos.xml en src/main/resources/");
            return;
        }
        
        
        //Lee el XML
         Contratos contratos = XMLManager.leerContratos(inputStream);
        if (contratos == null || contratos.getLista() == null) {
            System.err.println("No se pudieron cargar contratos del XML");
            return;
        }
        
        System.out.println("XML cargado: " + contratos.getLista().size() + " contratos");
        
        // 4. Crear tabla e insertar datos
        try {
            ContratoDAO dao = new ContratoDAO();
            dao.crearTabla();
            
            for (Contrato cont : contratos.getLista()) {
                System.out.println("Procesando NIF: " + cont.getnif());
                ContratoDAO.insertarContrato(cont);
            }
            
        } catch (SQLException ex) {
            System.err.println("Error SQL: " + ex.getMessage());
            ex.printStackTrace();
            return;
        }
            // Borramos el contenido del elemento TipoContrato
            for (Contrato cont : contratos.getLista()) {
                if (cont.getTipoContrato() != null && cont.getTipoContrato().trim().isEmpty()) {
                    cont.setTipoContrato(null);
                }
            }
            // Creamos el XML de salida sin el elemento TipoContrato
            XMLManager.generarXMLSinTipo(contratos, "contratos_sin_tipo.xml");
            System.out.println("Documento XML creado sin el campo 'tipo_contrato' correctamente.");
        }
        
        
    }
    

