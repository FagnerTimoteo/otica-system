package com.otica.system.service;

import com.otica.system.DTO.request.UsuarioRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.otica.system.model.Usuario;
import com.otica.system.repository.UsuarioRepository;

import java.time.LocalDateTime;

@Service
public class UsuarioService {
	
	@Autowired
	private UsuarioRepository repository;
	
	public Usuario save(UsuarioRequestDTO dto) {

		Usuario usuario = new Usuario();

		usuario.setNome(dto.getNome());
		usuario.setEmail(dto.getEmail());
		usuario.setSenha(dto.getSenha());
		usuario.setAtivo(true);
		usuario.setDataCadastro(LocalDateTime.now());
		usuario.setRole(dto.getRole());

		return repository.save(usuario);
	}
	
	public Usuario findById(Long id) {
		return repository.findById(id)
			.orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
	}
	
	public void deleteById(Long id) {
		repository.deleteById(id);
	}

	public Usuario updateById(Long id, UsuarioRequestDTO dto) {
		return repository.findById(id).map( usuarioExistente -> {
			usuarioExistente.setNome(dto.getNome());
			usuarioExistente.setEmail(dto.getEmail());
			usuarioExistente.setRole(dto.getRole());
			
			return repository.save(usuarioExistente);
		}).orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
	}
}
