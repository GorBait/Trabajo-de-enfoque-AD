
package com.mycompany.trabajo_enfoque_ad;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "contratos")
@XmlAccessorType(XmlAccessType.FIELD)
public class ContratosSinTipo {
    
    @XmlElement(name = "contrato")
    private List<ContratoSinTipo> lista = new ArrayList<>();

    public ContratosSinTipo() {
    }
    public ContratosSinTipo (List<ContratoSinTipo> lista) {
        this.lista = lista;
    }
    
    public void agregarContrato(ContratoSinTipo contrato) {
        lista.add(contrato);
    }
    
    
}
