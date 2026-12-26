package com.otica.system.DTO.response;

import com.otica.system.model.Fornecedor;
import com.otica.system.model.ItemPedido;
import com.otica.system.model.TipoProduto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProdutoResponseDTO {

    private Long id;

    private String nome;
    private BigDecimal precoVenda;
    private BigDecimal precoCusto;
    private Integer quantidadeEstoque;
    private String sku;
    private Boolean ativo;
    private TipoProduto tipo;
    private Fornecedor fornecedor;

    private List<ItemPedido> itens;
}
