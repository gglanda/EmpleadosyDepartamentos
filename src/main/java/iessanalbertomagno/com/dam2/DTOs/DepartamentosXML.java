package iessanalbertomagno.com.dam2.DTOs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "departamentos")
@XmlAccessorType(XmlAccessType.FIELD)
public  class DepartamentosXML {
    @XmlElement(name = "departamento")
    public List<DepartamentoXML> lista = new ArrayList<>();
}