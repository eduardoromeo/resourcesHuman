package com.example.hr;

import java.util.HashMap;
import java.util.Map;

public class UsuarioRepository {
    private Map<String,Usuario> users = new HashMap<>();
    private static UsuarioRepository instance = new UsuarioRepository();

    private UsuarioRepository() {}

    public static UsuarioRepository getInstance() { return instance; }

    public void createForEmpleado(Empleado e) {
        String username = (e.getNombre()+"."+e.getApellido()).toLowerCase();
        String password = "changeme";
        // Ensure unique username
        String candidate = username;
        int i = 1;
        while (users.containsKey(candidate)) {
            candidate = username + i;
            i++;
        }
        users.put(candidate, new Usuario(candidate, password));
    }

    public boolean exists(String username) { return users.containsKey(username); }

    public void clear() { users.clear(); }
}