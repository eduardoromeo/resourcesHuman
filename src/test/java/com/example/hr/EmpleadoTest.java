package com.example.hr;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoTest {

    @AfterEach
    public void tearDown() {
        EmployeeRepository.getInstance().clear();
        UsuarioRepository.getInstance().clear();
    }

    @Test
    public void deberiaRegistrarEmpleadoValido() {
        Empleado empleado = new Empleado("Juan","Perez","1001");
        boolean resultado = empleado.registrar();
        assertTrue(resultado);
        assertTrue(EmployeeRepository.getInstance().exists("1001"));
        assertTrue(UsuarioRepository.getInstance().exists("juan.perez"));
    }

    @Test
    public void noDebeRegistrarEmpleadoConCedulaDuplicada() {
        Empleado e1 = new Empleado("Ana","Lopez","2002");
        Empleado e2 = new Empleado("Pedro","Gomez","2002");
        assertTrue(e1.registrar());
        assertFalse(e2.registrar());
    }

    @Test
    public void noDebeRegistrarEmpleadoConDatosInvalidos() {
        Empleado e = new Empleado("","","abc");
        assertFalse(e.registrar());
    }
}