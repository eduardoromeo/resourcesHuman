package com.orangehrm.user;

import com.orangehrm.user.repo.InMemoryUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {
    @BeforeEach
    public void setup() {
        InMemoryUserRepository.getInstance().clearForTests();
    }

    @Test
    public void noDeberiaPermitirUsuarioDuplicado() {
        
        Usuario usuario = new Usuario("admin");
        boolean resultado = usuario.crear();
        assertFalse(resultado);
    }

    @Test
    public void noDeberiaPermitirContrasenasDiferentes() {
        Usuario usuario = new Usuario("jperez","123456","654321");
        boolean resultado = usuario.crear();
        assertFalse(resultado);
    }

    @Test
    public void deberiaCrearUsuarioConContrasenasIguales() {
        Usuario usuario = new Usuario("jperez","123456","123456");
        boolean resultado = usuario.crear();
        assertTrue(resultado);
    }

    @Test
    public void noDeberiaPermitirPasswordNullConConfirmPasswordPresente() {
        Usuario usuario = new Usuario("jperez",null,"123456");
        boolean resultado = usuario.crear();
        assertFalse(resultado);
    }

    @Test
    public void noDeberiaPermitirConfirmPasswordNullConPasswordPresente() {
        Usuario usuario = new Usuario("jperez","123456",null);
        boolean resultado = usuario.crear();
        assertFalse(resultado);
    }

    @Test
    public void noDeberiaPermitirNombreUsuarioNull() {
        Usuario usuario = new Usuario(null,"123456","123456");
        boolean resultado = usuario.crear();
        assertFalse(resultado);
    }
}
