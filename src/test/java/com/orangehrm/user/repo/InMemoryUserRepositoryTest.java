package com.orangehrm.user.repo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InMemoryUserRepositoryTest {
    private InMemoryUserRepository repo;

    @BeforeEach
    public void setup() {
        repo = InMemoryUserRepository.getInstance();
        repo.clearForTests();
    }

    @Test
    public void deberiaAgregarUsuarioNuevo() {
        boolean resultado = repo.addUser("juan");
        assertTrue(resultado);
        assertTrue(repo.exists("juan"));
    }

    @Test
    public void noDeberiaAgregarUsuarioDuplicado() {
        assertFalse(repo.addUser("admin"));
    }

    @Test
    public void noDeberiaAgregarUsuarioVacio() {
        assertFalse(repo.addUser(""));
    }

    @Test
    public void noDeberiaAgregarUsuarioNull() {
        assertFalse(repo.addUser(null));
    }

    @Test
    public void existsDevuelveFalseParaUsuarioNull() {
        assertFalse(repo.exists(null));
    }

    @Test
    public void existsDevuelveFalseParaUsuarioNoExistente() {
        assertFalse(repo.exists("noexiste"));
    }

    @Test
    public void clearForTestsReiniciaElRepositorio() {
        repo.addUser("nuevo");
        assertTrue(repo.exists("nuevo"));
        repo.clearForTests();
        assertFalse(repo.exists("nuevo"));
        assertTrue(repo.exists("admin"));
    }
}
