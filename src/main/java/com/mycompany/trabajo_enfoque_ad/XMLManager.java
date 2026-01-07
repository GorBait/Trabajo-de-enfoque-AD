package com.mycompany.trabajo_enfoque_ad;


import java.io.File;
import java.io.InputStream;
import org.w3c.dom.*;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

public class XMLManager {


    private static String getCellValue(Node cell) {
        NodeList dataList = ((Element) cell).getElementsByTagName("ss:Data");
        if (dataList.getLength() > 0) {
            return dataList.item(0).getTextContent().trim();
        }
        return "";
    }
    
    public static Contratos leerContratos(InputStream input) {
        try {

            JAXBContext contexto = JAXBContext.newInstance(Contratos.class);
            Unmarshaller unmarshaller = contexto.createUnmarshaller();

            return (Contratos) unmarshaller.unmarshal(input);
            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    
    public static void generarXMLSinTipo(Contratos contratos, String rutaArchivo) {
    try {
        // Crear lista de contratos sin tipoContrato
        ContratosSinTipo contratosSinTipo = new ContratosSinTipo();
        
        for (Contrato cont : contratos.getLista()) {
            ContratoSinTipo contratoSinTipo = new ContratoSinTipo(cont);
            contratosSinTipo.agregarContrato(contratoSinTipo);
        }
        
        // Generar XML con la nueva clase
        JAXBContext contexto = JAXBContext.newInstance(ContratosSinTipo.class);
        Marshaller marshaller = contexto.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        marshaller.marshal(contratosSinTipo, new File(rutaArchivo));
        
        System.out.println("Documento XML creado correctamente (sin tipoContrato): " + rutaArchivo);
        
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}