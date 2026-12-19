package com.otica.system.controller;

import com.otica.system.DTO.request.ClienteRequestDTO;
import com.otica.system.DTO.response.ClienteResponseDTO;
import com.otica.system.mapper.ClienteMapper;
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

import com.otica.system.model.Cliente;
import com.otica.system.service.ClienteService;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
	
	private final ClienteService service;
	
	public ClienteController(ClienteService service) {
		this.service = service;
	}
	
	@PostMapping
	public ResponseEntity<ClienteResponseDTO> save(
			@Valid @RequestBody ClienteRequestDTO requestDTO) {

		Cliente cliente = service.save(requestDTO);

		return ResponseEntity.status(HttpStatus.CREATED).body(ClienteMapper.toDTO(cliente));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ClienteResponseDTO> findById(@PathVariable Long id) {
		Cliente cliente = service.findById(id);
		return ResponseEntity.ok(ClienteMapper.toDTO(cliente));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ClienteResponseDTO> updateById(
			@PathVariable Long id, @RequestBody ClienteRequestDTO requestDTO) {

		Cliente cliente = service.updateById(id, requestDTO);

		return ResponseEntity.ok(ClienteMapper.toDTO(cliente));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Object> deletar(@PathVariable Long id) {
		service.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
