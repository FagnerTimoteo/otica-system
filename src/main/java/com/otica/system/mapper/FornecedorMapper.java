package com.otica.system.mapper;

import com.otica.system.DTO.response.FornecedorResponseDTO;
import com.otica.system.model.Fornecedor;

public class FornecedorMapper {

    public static FornecedorResponseDTO toDTO(Fornecedor entity) {
        FornecedorResponseDTO dto = new FornecedorResponseDTO();

        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setTelefone(entity.getTelefone());
        dto.setEmail(entity.getEmail());

        return dto;
    }
}
