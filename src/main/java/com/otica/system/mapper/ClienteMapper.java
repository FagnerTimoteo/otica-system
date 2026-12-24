package com.otica.system.mapper;

import com.otica.system.DTO.response.ClienteResponseDTO;
import com.otica.system.model.Cliente;

public class ClienteMapper {

    public static ClienteResponseDTO toDTO(Cliente cliente) {
        ClienteResponseDTO dto = new ClienteResponseDTO();

        dto.setId(cliente.getId());
        dto.setNome(cliente.getNome());
        dto.setCpf(cliente.getCpf());
        dto.setTelefone(cliente.getTelefone());
        dto.setEmail(cliente.getEmail());
        dto.setDataCadastro(cliente.getDataCadastro());
        dto.setAtivo(cliente.getAtivo());

        return dto;
    }
}
