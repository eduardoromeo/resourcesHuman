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
}
