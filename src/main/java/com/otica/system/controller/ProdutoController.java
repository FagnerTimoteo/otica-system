package com.otica.system.controller;

import com.otica.system.DTO.request.ProdutoRequestDTO;
import com.otica.system.DTO.response.ProdutoResponseDTO;
import com.otica.system.mapper.ProdutoMapper;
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

import com.otica.system.model.Produto;
import com.otica.system.service.ProdutoService;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

	private final ProdutoService service;
	
	public ProdutoController(ProdutoService service) {
		this.service = service;
	}
	
	@PostMapping
	public ResponseEntity<ProdutoResponseDTO> save(
			@Valid @RequestBody ProdutoRequestDTO requestDTO) {
		Produto produto = service.save(requestDTO);

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ProdutoMapper.toDTO(produto));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ProdutoResponseDTO> findById(@PathVariable Long id) {
		Produto produto = service.findById(id);
		return ResponseEntity.ok(ProdutoMapper.toDTO(produto));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ProdutoResponseDTO> updateById(
			@PathVariable Long id, @Valid @RequestBody ProdutoRequestDTO requestDTO) {
		Produto produto = service.updateById(id, requestDTO);

		return ResponseEntity.ok(ProdutoMapper.toDTO(produto));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Object> deletar(@PathVariable Long id) {
		service.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
