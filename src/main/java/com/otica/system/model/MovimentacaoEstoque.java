package com.otica.system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class MovimentacaoEstoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Produto produto;
    private Usuario usuario;
    private Pedido pedido;
    private TipoMovimentacao tipo;
    private int quantidade;
    private LocalDateTime dataMovimentao;
    private String justificativa;
}
