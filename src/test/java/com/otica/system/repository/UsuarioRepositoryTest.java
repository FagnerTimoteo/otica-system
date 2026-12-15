package com.otica.system.repository;

import com.otica.system.model.Role;
import com.otica.system.model.Usuario;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = {
        "spring.flyway.enabled=false"
})
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository repository;

    @Test
    @DisplayName("Deve salvar e buscar um usuário")
    public void deveSalvarEBuscarUsuario() {
        // Arrange
        Usuario usuario = new Usuario();

        usuario.setNome("João da Silva");
        usuario.setEmail("joao@email.com");
        usuario.setSenha("87999999999");
        usuario.setRole(Role.ADMIN);
        usuario.setAtivo(true);

        // Act
        Usuario usuarioSalvo = repository.save(usuario);

        Optional<Usuario> resultado = repository.findById(usuarioSalvo.getId());

        // Assert
        assertThat(usuarioSalvo.getId()).isNotNull();
        assertThat(resultado).isPresent();
        assertThat(resultado.get().getNome()).isEqualTo("João da Silva");
        assertThat(resultado.get().getEmail()).isEqualTo("joao@email.com");
        assertThat(resultado.get().getRole()).isEqualTo(Role.ADMIN);
        assertThat(resultado.get().getAtivo()).isEqualTo(true);
        assertThat(resultado.get().getPedidos()).isNull();
    }
}
