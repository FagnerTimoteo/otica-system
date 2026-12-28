package com.otica.system.controller;

import com.otica.system.DTO.request.UsuarioRequestDTO;
import com.otica.system.DTO.response.UsuarioResponseDTO;
import com.otica.system.mapper.UsuarioMapper;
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

import com.otica.system.model.Usuario;
import com.otica.system.service.UsuarioService;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

	private final UsuarioService service;
	
	public UsuarioController(UsuarioService service) {
		this.service = service;
	}
	
	@PostMapping
	public ResponseEntity<UsuarioResponseDTO> save(@RequestBody UsuarioRequestDTO requestDTO) {
		Usuario usuario = service.save(requestDTO);

		return ResponseEntity.status(HttpStatus.CREATED).body(UsuarioMapper.toDTO(usuario));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<UsuarioResponseDTO> findById(@PathVariable Long id) {
		Usuario usuario = service.findById(id);
		return ResponseEntity.ok(UsuarioMapper.toDTO(usuario));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<UsuarioResponseDTO> updateById(@PathVariable Long id, @RequestBody UsuarioRequestDTO requestDTO) {
		Usuario usuario = service.updateById(id, requestDTO);

		return ResponseEntity.ok(UsuarioMapper.toDTO(usuario));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Object> deletar(@PathVariable Long id) {
		service.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
