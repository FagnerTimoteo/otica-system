package com.otica.system.service;

import com.otica.system.DTO.request.ClienteRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.otica.system.model.Cliente;
import com.otica.system.repository.ClienteRepository;

import java.time.LocalDateTime;

@Service
public class ClienteService {
	
	@Autowired
	private ClienteRepository repository;
	
	public Cliente save(ClienteRequestDTO dto) {

		Cliente cliente = new Cliente();
		cliente.setNome(dto.getNome());
		cliente.setCpf(dto.getCpf());
		cliente.setEmail(dto.getEmail());
		cliente.setTelefone(dto.getTelefone());
		cliente.setAtivo(true);
		cliente.setDataCadastro(LocalDateTime.now());

		return repository.save(cliente);
	}
	
	public Cliente findById(Long id) {
		return repository.findById(id)
			.orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
	}
	
	public void deleteById(Long id) {
		repository.deleteById(id);
	}

	public Cliente updateById(Long id, ClienteRequestDTO dto) {

		Cliente clienteExistente = repository.findById(id)
			.orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

		clienteExistente.setNome(dto.getNome());
		clienteExistente.setCpf(dto.getCpf());
		clienteExistente.setTelefone(dto.getTelefone());
		clienteExistente.setEmail(dto.getEmail());

		return repository.save(clienteExistente);
	}
}
