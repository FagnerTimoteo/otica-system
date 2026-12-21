package com.otica.system.controller;

import com.otica.system.DTO.request.PagamentoRequestDTO;
import com.otica.system.DTO.response.PagamentoResponseDTO;
import com.otica.system.mapper.PagamentoMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.otica.system.model.Pagamento;
import com.otica.system.service.PagamentoService;

@RestController
@RequestMapping("/pagamentos")
public class PagamentoController {
	
	private final PagamentoService service;
	
	public PagamentoController(PagamentoService service) {
		this.service = service;
	}
	
	@PostMapping
	public ResponseEntity<PagamentoResponseDTO> save(
			@Valid @RequestBody PagamentoRequestDTO requestDTO) {
		Pagamento pagamento = service.save(requestDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(PagamentoMapper.toDTO(pagamento));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<PagamentoResponseDTO> findById(@PathVariable Long id) {
		Pagamento pagamento = service.findById(id);
		return ResponseEntity.ok(PagamentoMapper.toDTO(pagamento));
	}
}
