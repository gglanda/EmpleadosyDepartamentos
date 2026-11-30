package iessanalbertomagno.com.dam2.DTOs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
public  class EmpleadosXML {
    @XmlElement(name = "empleado")
    public List<EmpleadoXML> lista = new ArrayList<>();
}

