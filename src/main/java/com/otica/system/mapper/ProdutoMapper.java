package com.otica.system.mapper;

import com.otica.system.DTO.response.ProdutoResponseDTO;
import com.otica.system.model.Produto;

public class ProdutoMapper {

    public static ProdutoResponseDTO toDTO(Produto produto) {
        ProdutoResponseDTO dto = new ProdutoResponseDTO();

        dto.setId(produto.getId());
        dto.setNome(produto.getNome());
        dto.setPrecoVenda(produto.getPrecoVenda());
        dto.setPrecoCusto(produto.getPrecoCusto());
        dto.setQuantidadeEstoque(produto.getQuantidadeEstoque());
        dto.setSku(produto.getSku());
        dto.setAtivo(produto.getAtivo());
        dto.setTipo(produto.getTipo());
        dto.setFornecedor(produto.getFornecedor());

        return dto;
    }
}
