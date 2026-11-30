package iessanalbertomagno.com.dam2.models;

import java.time.LocalDate;

public class Empleado {
    private String nombre;
    private double sueldo;
    private int año;
    private LocalDate antiguedad;
    private Integer idDep;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getSueldo() { return sueldo; }
    public void setSueldo(double sueldo) { this.sueldo = sueldo; }
    public int getAño() { return año; }
    public void setAño(int año) { this.año = año; }
    public LocalDate getAntiguedad() { return antiguedad; }
    public void setAntiguedad(LocalDate antiguedad) { this.antiguedad = antiguedad; }
    public Integer getIdDep() { return idDep; }
    public void setIdDep(Integer idDep) { this.idDep = idDep; }
}