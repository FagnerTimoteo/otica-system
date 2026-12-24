package com.otica.system.mapper;

import com.otica.system.DTO.response.FornecedorResponseDTO;
import com.otica.system.model.Fornecedor;

public class FornecedorMapper {

    public static FornecedorResponseDTO toDTO(Fornecedor fornecedor) {
        FornecedorResponseDTO dto = new FornecedorResponseDTO();

        dto.setId(fornecedor.getId());
        dto.setNome(fornecedor.getNome());
        dto.setTelefone(fornecedor.getTelefone());
        dto.setEmail(fornecedor.getEmail());
        dto.setDocumento(fornecedor.getDocumento());
        dto.setAtivo(fornecedor.getAtivo());

        return dto;
    }
}
