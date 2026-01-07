
package com.mycompany.trabajo_enfoque_ad;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.List;

@XmlRootElement(name = "contratos")
class Contratos {
    private List<Contrato> lista;
    
    public Contratos() {
    }

    public Contratos(List<Contrato> lista) {
        this.lista = lista;
    }
    

    @XmlElement(name = "contrato")
    public List<Contrato> getLista() {
        return lista;
    }

    public void setLista(List<Contrato> lista) {
        this.lista = lista;
    }
}
