package com.example.hr;

import java.util.HashMap;
import java.util.Map;

public class EmployeeRepository {
    private Map<String,Empleado> storage = new HashMap<>();
    private static EmployeeRepository instance = new EmployeeRepository();

    private EmployeeRepository() {}

    public static EmployeeRepository getInstance() {
        return instance;
    }

    public synchronized boolean save(Empleado e) {
        if (storage.containsKey(e.getCedula())) return false;
        storage.put(e.getCedula(), e);
        // Simulate user creation
        UsuarioRepository.getInstance().createForEmpleado(e);
        return true;
    }

    public void clear() { storage.clear(); }

    public boolean exists(String cedula) { return storage.containsKey(cedula); }
}