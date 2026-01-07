
package com.mycompany.trabajo_enfoque_ad;

public class Contrato {

    // Atributos 
    private String nif;
    private String expediente;
    private String fechaAdjudicacion;
    private double importe;
    private String adjudicatario;
    private String objeto;
    private String tipoContrato; 
    
    
    public Contrato (){
        
    }

    // Constructor 
    public Contrato(String nif, String expediente, String fechaAdjudicacion, double importe, String adjudicatario, String objeto, String tipoContrato) {
        this.nif = nif;
        this.expediente = expediente;
        this.fechaAdjudicacion = fechaAdjudicacion;
        this.importe = importe;
        this.adjudicatario = adjudicatario;
        this.objeto = objeto;
        this.tipoContrato = tipoContrato;
    }
    
    // --- Getters y Setters ---

    public String getnif() { return nif; }
    public void setnif(String nif) { this.nif = nif; }

    public String getExpediente() {
        return expediente;
    }

    public void setExpediente(String expediente) {
        this.expediente = expediente;
    }

    public String getFechaAdjudicacion() {
        return fechaAdjudicacion;
    }

    public void setFechaAdjudicacion(String fechaAdjudicacion) {
        this.fechaAdjudicacion = fechaAdjudicacion;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    public String getAdjudicatario() {
        return adjudicatario;
    }

    public void setAdjudicatario(String adjudicatario) {
        this.adjudicatario = adjudicatario;
    }

    public String getObjeto() {
        return objeto;
    }

    public void setObjeto(String objeto) {
        this.objeto = objeto;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }
    
    
    @Override
    public String toString() {
        return "Contrato [Id=" + nif + ", Objeto=" + objeto + "]";
    }
}
