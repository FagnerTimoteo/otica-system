package com.otica.system.controller;

import com.otica.system.DTO.request.FornecedorRequestDTO;
import com.otica.system.DTO.response.FornecedorResponseDTO;
import com.otica.system.mapper.FornecedorMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.otica.system.model.Fornecedor;
import com.otica.system.service.FornecedorService;

@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {

	private final FornecedorService service;
	
	public FornecedorController(FornecedorService service) {
		this.service = service;
	}
	
	@PostMapping
	public ResponseEntity<FornecedorResponseDTO> save(
			@Valid @RequestBody FornecedorRequestDTO requestDTO) {

		Fornecedor fornecedor = service.save(requestDTO);

		return ResponseEntity.status(HttpStatus.CREATED).body(FornecedorMapper.toDTO(fornecedor));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<FornecedorResponseDTO> findById(@PathVariable Long id) {
		Fornecedor fornecedor = service.findById(id);
		return ResponseEntity.ok(FornecedorMapper.toDTO(fornecedor));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<FornecedorResponseDTO> updateById(
			@PathVariable Long id, @RequestBody FornecedorRequestDTO requestDTO) {
		Fornecedor fornecedor = service.updateById(id, requestDTO);

		return ResponseEntity.ok(FornecedorMapper.toDTO(fornecedor));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Object> deletar(@PathVariable Long id) {
		service.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
