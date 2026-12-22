package com.otica.system.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Receita {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	 
	@ManyToOne
    @JoinColumn(name = "cliente_id")
	private Cliente cliente;
	
	private BigDecimal esferaOD;
	private BigDecimal esferaOE;

	private BigDecimal eixoOD;
	private BigDecimal eixoOE;

	private BigDecimal cilindroOD;
	private BigDecimal cilindroOE;

	private BigDecimal adicaoOD;
	private BigDecimal adicaoOE;

	private BigDecimal distanciaPupilar;
	private LocalDateTime dataReceita;
	private String observacoes;
}
