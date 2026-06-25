package com.orangehrm.employee;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoTest {
    @Test
    public void deberiaRegistrarEmpleadoValido() {
        Empleado empleado = new Empleado("Juan","Perez","1001");
        boolean resultado = empleado.registrar();
        assertTrue(resultado);
    }

    @Test
    public void noDeberiaPermitirApellidoVacio() {
        Empleado empleado = new Empleado("Juan","","1001");
        boolean resultado = empleado.registrar();
        assertFalse(resultado);
    }

    @Test
    public void noDeberiaPermitirNumeroEmpleadoVacio() {
        Empleado empleado = new Empleado("Juan","Perez",
                "");
        boolean resultado = empleado.registrar();
        assertFalse(resultado);
    }
}
