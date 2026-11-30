package iessanalbertomagno.com.dam2.ui;


import iessanalbertomagno.com.dam2.myLib.UserMethods;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import iessanalbertomagno.com.dam2.models.Departamento;
import iessanalbertomagno.com.dam2.models.Empleado;
import iessanalbertomagno.com.dam2.DTOs.*;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;


import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MainMenu {
    private Scanner scanner = new Scanner(System.in);
    private boolean exitMenu = false;

    // Variables para guardar el estado entre los pasos del menú
    private List<Empleado> empleadosTeclado = new ArrayList<>();
    private List<Departamento> departamentos = new ArrayList<>();
    private List<Empleado> empleadosJson = new ArrayList<>();

    public void showMenu() {
        UserMethods userMethods = new UserMethods();
        do {
            userMethods.myPrinter("===== App de Empleados y Departamentos =====");
            userMethods.myPrinter("Elije una opción: ");
            userMethods.myPrinter("1. Introducir datos de empleados en un CSV");
            userMethods.myPrinter("2. Crear los objetos a partir de departamentos.xml (JAXB)");
            userMethods.myPrinter("3. Asignar empleados a un departamento");
            userMethods.myPrinter("4. Cargar los nuevos empleados desde nuevosEmpleados.json");
            userMethods.myPrinter("5. Generar un XML y un JSON con la información de la empresa");
            userMethods.myPrinter("0. Exit.");
            processOption(requestOption());
        } while (!exitMenu);
    }

    private String requestOption() {
        return this.scanner.nextLine();
    }

    private void processOption(String option) {
        UserMethods userMethods = new UserMethods();
        switch (option) {
            case "0" -> {
                exitMenu = true;
                userMethods.myPrinter("Programa terminado.");
            }

            case "1" -> {
                userMethods.myPrinter("----- Alta de empleados -----");
                empleadosTeclado.clear();
                String continuar = "s";

                while (continuar.equalsIgnoreCase("s")) {
                    Empleado empleado = new Empleado();
                    empleado.setNombre(userMethods.requestString("Nombre del empleado: "));

                    String sueldoTexto = userMethods.requestString("Sueldo: ");
                    empleado.setSueldo(Double.parseDouble(sueldoTexto));

                    empleado.setAño(userMethods.requestInteger("Año de nacimiento: "));

                    String fechaTexto = userMethods.requestStringRegex("Fecha de antigüedad (aaaa-mm-dd): ", "^\\d{4}-\\d{2}-\\d{2}$");
                    empleado.setAntiguedad(LocalDate.parse(fechaTexto));

                    empleadosTeclado.add(empleado);
                    continuar = userMethods.requestString("¿Desea añadir otro empleado? (s/n): ");
                }

                try (PrintWriter writer = new PrintWriter(new FileWriter("empleados.csv"))) {
                    for (Empleado emp : empleadosTeclado) {
                        writer.println(emp.getNombre() + "," + emp.getSueldo() + "," + emp.getAño() + "," + emp.getAntiguedad());
                    }
                    userMethods.myPrinter("Empleados guardados correctamente en empleados.csv");
                } catch (Exception e) {
                    userMethods.myPrinter("Error al guardar en CSV: " + e.getMessage());
                }
            }

            case "2" -> {
                userMethods.myPrinter("----- Leyendo departamentos.xml con JAXB -----");
                try {
                    Path pathDept = userMethods.fileToRead("Introduce la ruta del archivo departamentos.xml: ");

                    JAXBContext context = JAXBContext.newInstance(DepartamentosXML.class);
                    Unmarshaller unmarshaller = context.createUnmarshaller();
                    DepartamentosXML xml = (DepartamentosXML) unmarshaller.unmarshal(pathDept.toFile());

                    departamentos.clear();
                    for (DepartamentoXML dx : xml.lista) {
                        Departamento dep = new Departamento();
                        dep.setId(Integer.parseInt(dx.id));
                        dep.setNombre(dx.nombre);
                        dep.setLocalidad(dx.localidad);
                        departamentos.add(dep);
                    }
                    userMethods.myPrinter("Departamentos cargados correctamente. Total: " + departamentos.size());

                } catch (JAXBException e) {
                    userMethods.myPrinter("Error de JAXB al leer el XML: " + e.getMessage());
                } catch (Exception e) {
                    userMethods.myPrinter("Error al leer XML: " + e.getMessage());
                }
            }

            case "3" -> {
                userMethods.myPrinter("----- Asignar departamento a empleados del teclado -----");
                if (empleadosTeclado.isEmpty()) {
                    userMethods.myPrinter("No hay empleados cargados. Ejecuta el Paso 1 primero.");
                    return;
                }
                if (departamentos.isEmpty()) {
                    userMethods.myPrinter("No hay departamentos cargados. Ejecuta la opción 2 primero.");
                    return;
                }

                for (Empleado emp : empleadosTeclado) {
                    userMethods.myPrinter("Empleado: " + emp.getNombre());
                    userMethods.myPrinter("Departamentos disponibles:");
                    for (Departamento dep : departamentos) {
                        userMethods.myPrinter("  ID: " + dep.getId() + " - Nombre: " + dep.getNombre());
                    }
                    int idElegido = userMethods.requestInteger("Introduce el ID del departamento para " + emp.getNombre() + ": ");
                    emp.setIdDep(idElegido);
                }
                userMethods.myPrinter("Departamentos asignados correctamente.");
            }

            case "4" -> {
                userMethods.myPrinter("----- Cargando JSON -----");
                try {
                    Path pathJson = userMethods.fileToRead("Introduce la ruta del archivo nuevosEmpleados.json: ");

                    ObjectMapper mapper = new ObjectMapper();
                    mapper.registerModule(new JavaTimeModule());

                    empleadosJson = mapper.readValue(pathJson.toFile(),
                            mapper.getTypeFactory().constructCollectionType(List.class, Empleado.class));

                    LocalDate hoy = LocalDate.now();
                    for (Empleado emp : empleadosJson) {
                        emp.setAntiguedad(hoy);
                    }
                    userMethods.myPrinter("Empleados JSON cargados y actualizados con la fecha de hoy. Total: " + empleadosJson.size());
                } catch (Exception e) {
                    userMethods.myPrinter("Error al leer JSON: " + e.getMessage());
                }
            }

            case "5" -> {
                userMethods.myPrinter("-----  Generando archivos de Empresa -----");
                if (departamentos.isEmpty()) {
                    userMethods.myPrinter("No hay datos suficientes. Ejecuta los pasos anteriores primero.");
                    return;
                }

                List<Empleado> todosLosEmpleados = new ArrayList<>();
                todosLosEmpleados.addAll(empleadosTeclado);
                todosLosEmpleados.addAll(empleadosJson);

                // ---  Generar empresa.xml con JAXB ---
                try {
                    userMethods.myPrinter("---- Generar empresa.xml con JAXB  -----");
                    //Path pathXmlOut = userMethods.fileToWrite("Introduce la ruta para guardar empresa.xml: ");
                    final Path pathXmlOut = Path.of("src/main/resources/empresa.xml");

                    EmpresaXML empresa = new EmpresaXML();

                    empresa.departamentos = new DepartamentosXML();
                    for (Departamento dep : departamentos) {
                        DepartamentoXML dx = new DepartamentoXML();
                        dx.id = dep.getId().toString();
                        dx.nombre = dep.getNombre();
                        dx.localidad = dep.getLocalidad();
                        empresa.departamentos.lista.add(dx);
                    }

                    empresa.empleados = new EmpleadosXML();
                    for (Empleado emp : todosLosEmpleados) {
                        EmpleadoXML ex = new EmpleadoXML();
                        ex.nombre = emp.getNombre();
                        ex.sueldo = String.valueOf(emp.getSueldo());
                        ex.anioNacimiento = String.valueOf(emp.getAño());
                        ex.antiguedad = emp.getAntiguedad().toString(); // aaaa-mm-dd
                        ex.idDep = emp.getIdDep().toString();
                        empresa.empleados.lista.add(ex);
                    }

                    JAXBContext context = JAXBContext.newInstance(EmpresaXML.class);
                    Marshaller marshaller = context.createMarshaller();
                    marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
                    marshaller.marshal(empresa, pathXmlOut.toFile());

                    userMethods.myPrinter("Archivo src/main/resources/empresa.xml generado correctamente.");

                } catch (JAXBException e) {
                    userMethods.myPrinter("Error de JAXB al escribir el XML: " + e.getMessage());
                } catch (Exception e) {
                    userMethods.myPrinter("Error al escribir archivo XML: " + e.getMessage());
                }

                // ---  Generar empresa.json con Jackson ---
                try {
                    userMethods.myPrinter("---- Generar empresa.json con Jackson -----");

                    //Path pathJsonOut = userMethods.fileToWrite("Introduce la ruta para guardar empresa.json: ");
                    final Path pathJsonOut = Path.of("src/main/resources/empresa.json");
                    Map<String, Object> empresaMap = new LinkedHashMap<>();
                    empresaMap.put("departamentos", departamentos);
                    empresaMap.put("empleados", todosLosEmpleados);

                    ObjectMapper mapperOut = new ObjectMapper();
                    mapperOut.registerModule(new JavaTimeModule());
                    mapperOut.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
                    mapperOut.writerWithDefaultPrettyPrinter().writeValue(pathJsonOut.toFile(), empresaMap);

                    userMethods.myPrinter("Archivo src/main/resources/empresa.json generado correctamente.");
                } catch (Exception e) {
                    userMethods.myPrinter("Error al escribir archivo JSON: " + e.getMessage());
                }
            }

            default -> userMethods.myPrinter("Opción equivocada: Seleccione un número válido..");
        }
    }
}