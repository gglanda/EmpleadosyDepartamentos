package iessanalbertomagno.com.dam2.DTOs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public  class EmpleadoXML {
    @XmlElement(name = "nombre")
    public String nombre;
    @XmlElement(name = "sueldo")
    public String sueldo;
    @XmlElement(name = "anioNacimiento")
    public String anioNacimiento;
    @XmlElement(name = "antiguedad")
    public String antiguedad;
    @XmlElement(name = "idDep")
    public String idDep;
}