package iessanalbertomagno.com.dam2.DTOs;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public  class DepartamentoXML {
    @XmlAttribute(name = "id")
    public String id;
    @XmlElement(name = "nombre")
    public String nombre;
    @XmlElement(name = "localidad")
    public String localidad;
}