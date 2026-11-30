package iessanalbertomagno.com.dam2.DTOs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "empresa")
@XmlAccessorType(XmlAccessType.FIELD)
public  class EmpresaXML {
    @XmlElement(name = "departamentos")
    public DepartamentosXML departamentos;
    @XmlElement(name = "empleados")
    public EmpleadosXML empleados;
}
