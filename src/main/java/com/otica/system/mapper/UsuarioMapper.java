package com.otica.system.mapper;

import com.otica.system.DTO.response.UsuarioResponseDTO;
import com.otica.system.model.Usuario;

public class UsuarioMapper {

    public static UsuarioResponseDTO toDTO(Usuario usuario) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();

        dto.setId(usuario.getId());
        dto.setNome(usuario.getNome());
        dto.setEmail(usuario.getEmail());
        dto.setAtivo(usuario.getAtivo());
        dto.setDataCadastro(usuario.getDataCadastro());
        dto.setRole(usuario.getRole());
        dto.setPedidos(usuario.getPedidos());

        return dto;
    }
}
