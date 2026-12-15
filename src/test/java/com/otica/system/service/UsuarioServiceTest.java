package com.otica.system.service;

import com.otica.system.model.Role;
import com.otica.system.model.Usuario;
import com.otica.system.repository.UsuarioRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository repository;

    @InjectMocks
    private UsuarioService service;

    @Test
    @DisplayName("Deve cadastrar um usuário")
    public void deveCadastrarCliente() {

        // Arrange
        Usuario usuario = new Usuario();

        usuario.setNome("João da Silva");
        usuario.setEmail("joao@email.com");
        usuario.setSenha("87999999999");
        usuario.setRole(Role.ADMIN);
        usuario.setAtivo(true);

        when(repository.save(any(Usuario.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Usuario resultado = service.save(usuario);

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.getNome()).isEqualTo("João da Silva");
        assertThat(resultado.getEmail()).isEqualTo("joao@email.com");
        assertThat(resultado.getRole()).isEqualTo(Role.ADMIN);
        assertThat(resultado.getAtivo()).isEqualTo(true);
        assertThat(resultado.getPedidos()).isNull();

        verify(repository, times(1)).save(any(Usuario.class));
    }


    @Test
    @DisplayName("Deve buscar um usuário pelo ID")
    void deveBuscarUsuarioPorId() {

        //Arrange
        Long id = 1L;

        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario.setNome("Joao da Silva");

        when(repository.findById(id)).thenReturn(Optional.of(usuario));

        // Act
        Usuario resultado = service.findById(id);

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(id);
        assertThat(resultado.getNome()).isEqualTo("Joao da Silva");

        verify(repository, times(1)).findById(id);
    }

    @Test
    @DisplayName("Deve excluir um cliente pelo ID")
    void deveExcluirUsuarioPorId() {
        // Arrange
        Long id = 1L;

        //Act
        service.deleteById(id);

        //Assert
        verify(repository, times(1)).deleteById(id);
    }

    @Test
    @DisplayName("Deve atualizar um usuário")
    void deveAtualizarUsuario() {

        // Arrange
        Long id = 1L;

        Usuario usuarioExistente = new Usuario();
        usuarioExistente.setId(id);
        usuarioExistente.setNome("Joao");
        usuarioExistente.setEmail("joao@email.co");
        usuarioExistente.setRole(Role.ADMIN);
        usuarioExistente.setAtivo(true);

        Usuario usuarioAtualizado = new Usuario();
        usuarioAtualizado.setId(id);
        usuarioAtualizado.setNome("Joao da Silva");
        usuarioAtualizado.setEmail("joao.silva@email.com");
        usuarioAtualizado.setRole(Role.VENDEDOR);
        usuarioAtualizado.setAtivo(false);

        when(repository.findById(id))
                .thenReturn(Optional.of(usuarioExistente));

        when(repository.save(any(Usuario.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        //Act
        Usuario resultado = service.updateById(id,  usuarioAtualizado);

        //Assert
        assertThat(resultado.getId()).isEqualTo(id);
        assertThat(resultado.getNome()).isEqualTo("Joao da Silva");
        assertThat(resultado.getEmail()).isEqualTo("joao.silva@email.com");
        assertThat(resultado.getRole()).isEqualTo(Role.VENDEDOR);
        assertThat(resultado.getAtivo()).isEqualTo(false);

        verify(repository, times(1)).findById(id);
        verify(repository, times(1)).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao atualizar usuário inexistente")
    void deveLancarExcecaoAoAtualizarUsuarioInexistente() {

        // Arrange
        Long id = 1L;
        Usuario usuario = new Usuario();

        when(repository.findById(id)).thenReturn(Optional.empty());

        // Act e Assert
        assertThatThrownBy(() -> service.updateById(id, usuario))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Usuário não encontrado");

        verify(repository, times(1)).findById(id);
        verify(repository, never()).save(any(Usuario.class));
    }
}
