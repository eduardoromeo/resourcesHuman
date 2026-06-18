package com.example.hr;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import static org.junit.jupiter.api.Assertions.*;

public class RegistroEmpleadoSteps {

    @Dado("no hay empleados registrados")
    public void noHayEmpleados() {
        EmployeeRepository.getInstance().clear();
        UsuarioRepository.getInstance().clear();
    }

    @Cuando("registro un empleado con nombre {string} apellido {string} y cedula {string}")
    public void registroEmpleado(String nombre, String apellido, String cedula) {
        Empleado e = new Empleado(nombre, apellido, cedula);
        boolean ok = e.registrar();
        // store result in a simple place
        ScenarioContext.set("lastResult", ok);
        ScenarioContext.set("lastCedula", cedula);
    }

    @Entonces("el registro es exitoso y se crea el usuario {string}")
    public void registroExitoso(String username) {
        boolean ok = (Boolean) ScenarioContext.get("lastResult");
        assertTrue(ok);
        String cedula = (String) ScenarioContext.get("lastCedula");
        assertTrue(EmployeeRepository.getInstance().exists(cedula));
        assertTrue(UsuarioRepository.getInstance().exists(username));
    }
}