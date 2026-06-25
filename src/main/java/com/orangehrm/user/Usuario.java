package com.orangehrm.user;

import com.orangehrm.user.repo.InMemoryUserRepository;

public class Usuario {
    private String username;
    private String password;
    private String confirmPassword;

    public Usuario(String username) {
        this.username = username;
    }

    public Usuario(String username, String password, String confirmPassword) {
        this.username = username;
        this.password = password;
        this.confirmPassword = confirmPassword;
    }

    public boolean crear() {
        InMemoryUserRepository repo = InMemoryUserRepository.getInstance();
        if (username == null || username.isEmpty()) return false;
        // if passwords provided, validate they match
        if (password != null || confirmPassword != null) {
            if (password == null || confirmPassword == null) return false;
            if (!password.equals(confirmPassword)) return false;
        }
        return repo.addUser(username);
    }
}
