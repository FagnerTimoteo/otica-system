package com.otica.system.DTO.response;

import com.otica.system.model.Pedido;
import com.otica.system.model.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioResponseDTO {

        private Long id;

        private String nome;
        private String email;
        private Boolean ativo;
        private LocalDateTime dataCadastro;
        private Role role;
        private List<Pedido> pedidos;
}
