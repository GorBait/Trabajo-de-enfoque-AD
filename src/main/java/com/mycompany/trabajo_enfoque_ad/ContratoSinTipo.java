
package com.mycompany.trabajo_enfoque_ad;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.ArrayList;
import java.util.List;


    @XmlRootElement(name = "contrato")
@XmlAccessorType(XmlAccessType.FIELD)
public class ContratoSinTipo {
    
    @XmlElement(name = "adjudicatario")
    private String adjudicatario;
    
    @XmlElement(name = "fechaAdjudicacion")
    private String fechaAdjudicacion;
    
    @XmlElement(name = "importe")
    private Double importe;
    
    @XmlElement(name = "objeto")
    private String objeto;
    
    @XmlElement(name = "nif")
    private String nif;

    public ContratoSinTipo() {
    }
    
   
    
    // Constructor que copia de Contrato
    public ContratoSinTipo(Contrato original) {
        this.adjudicatario = original.getAdjudicatario();
        this.fechaAdjudicacion = original.getFechaAdjudicacion();
        this.importe = original.getImporte();
        this.objeto = original.getObjeto();
        this.nif = original.getnif();
    }

    public String getAdjudicatario() {
        return adjudicatario;
    }

    public String getFechaAdjudicacion() {
        return fechaAdjudicacion;
    }

    public Double getImporte() {
        return importe;
    }

    public String getObjeto() {
        return objeto;
    }

    public String getNif() {
        return nif;
    }

    public void setAdjudicatario(String adjudicatario) {
        this.adjudicatario = adjudicatario;
    }

    public void setFechaAdjudicacion(String fechaAdjudicacion) {
        this.fechaAdjudicacion = fechaAdjudicacion;
    }

    public void setImporte(Double importe) {
        this.importe = importe;
    }

    public void setObjeto(String objeto) {
        this.objeto = objeto;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }
    
    
    
   
}




