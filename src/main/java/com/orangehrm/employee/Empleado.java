package com.orangehrm.employee;

public class Empleado {
    private String nombre;
    private String apellido;
    private String numeroEmpleado;

    public Empleado(String nombre, String apellido, String numeroEmpleado) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.numeroEmpleado = numeroEmpleado;
    }

    public boolean registrar() {
        if (nombre == null || nombre.isEmpty()) return false;
        if (apellido == null || apellido.isEmpty()) return false;
        if (numeroEmpleado == null || numeroEmpleado.isEmpty()) return false;
        return true;
    }
}
