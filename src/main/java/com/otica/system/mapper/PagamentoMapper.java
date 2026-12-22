package com.otica.system.mapper;

import com.otica.system.DTO.response.PagamentoResponseDTO;
import com.otica.system.model.Pagamento;

public class PagamentoMapper {

    public static PagamentoResponseDTO toDTO(Pagamento pagamento) {
        PagamentoResponseDTO dto = new PagamentoResponseDTO();

        dto.setId(pagamento.getId());
        dto.setPedidoId(pagamento.getPedido().getId());
        dto.setTipo(pagamento.getMetodo());
        dto.setValor(pagamento.getValor());
        dto.setDataPagamento(pagamento.getDataPagamento());
        dto.setStatus(pagamento.getStatus());

        return  dto;
    }
}
