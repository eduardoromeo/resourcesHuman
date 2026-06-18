package com.example.hr;

public class Empleado {
    private String nombre;
    private String apellido;
    private String cedula;

    public Empleado(String nombre, String apellido, String cedula) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
    }

    public boolean registrar() {
        if (nombre == null || nombre.trim().isEmpty()) return false;
        if (apellido == null || apellido.trim().isEmpty()) return false;
        if (cedula == null || !cedula.matches("\\d+")) return false;
        // validar unicidad en repositorio simulado
        return EmployeeRepository.getInstance().save(this);
    }

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getCedula() { return cedula; }
}