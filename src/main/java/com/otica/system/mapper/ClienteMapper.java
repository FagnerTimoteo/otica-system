package com.otica.system.mapper;

import com.otica.system.DTO.response.ClienteResponseDTO;
import com.otica.system.model.Cliente;

public class ClienteMapper {

    public static ClienteResponseDTO toDTO(Cliente cliente) {
        ClienteResponseDTO clienteResponseDTO = new ClienteResponseDTO();

        clienteResponseDTO.setId(cliente.getId());
        clienteResponseDTO.setNome(cliente.getNome());
        clienteResponseDTO.setCpf(cliente.getCpf());
        clienteResponseDTO.setTelefone(cliente.getTelefone());
        clienteResponseDTO.setEmail(cliente.getEmail());
        clienteResponseDTO.setDataCadastro(cliente.getDataCadastro());

        return clienteResponseDTO;
    }
}
