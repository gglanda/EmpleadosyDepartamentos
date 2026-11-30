package iessanalbertomagno.com.dam2.models;


import jakarta.xml.bind.annotation.*;
import java.util.List;

@XmlRootElement(name = "empresa")
@XmlAccessorType(XmlAccessType.PROPERTY)
public class Empresa {
    private List<Departamento> departamentos;
    private List<Empleado> empleados;

    @XmlElementWrapper(name = "departamentos") // Crea una etiqueta <departamentos> que envuelve a los items
    @XmlElement(name = "departamento")
    public List<Departamento> getDepartamentos() { return departamentos; }
    public void setDepartamentos(List<Departamento> departamentos) { this.departamentos = departamentos; }

    @XmlElementWrapper(name = "empleados")
    @XmlElement(name = "empleado")
    public List<Empleado> getEmpleados() { return empleados; }
    public void setEmpleados(List<Empleado> empleados) { this.empleados = empleados; }
}