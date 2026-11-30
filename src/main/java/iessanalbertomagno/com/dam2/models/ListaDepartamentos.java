package iessanalbertomagno.com.dam2.models;


import jakarta.xml.bind.annotation.*;
import java.util.List;

@XmlRootElement(name = "departamentos")
@XmlAccessorType(XmlAccessType.PROPERTY)
public class ListaDepartamentos {
    private List<Departamento> departamento;

    @XmlElement(name = "departamento")
    public List<Departamento> getDepartamento() { return departamento; }
    public void setDepartamento(List<Departamento> departamento) { this.departamento = departamento; }
}