package com.otica.system.service;

import com.otica.system.DTO.request.FornecedorRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.otica.system.model.Fornecedor;
import com.otica.system.repository.FornecedorRepository;

@Service
public class FornecedorService {

	@Autowired
	private FornecedorRepository repository;
	
	public Fornecedor save(FornecedorRequestDTO dto) {
		Fornecedor fornecedor = new Fornecedor();
		fornecedor.setNome(dto.getNome());
		fornecedor.setEmail(dto.getEmail());
		fornecedor.setTelefone(dto.getTelefone());
		fornecedor.setDocumento(dto.getDocumento());
		fornecedor.setAtivo(true);

		return repository.save(fornecedor);
	}
	
	public Fornecedor findById(Long id) {
		return repository.findById(id)
			.orElseThrow(() -> new RuntimeException("Fornecedor não encontrado"));
	}
	
	public void deleteById(Long id) {
		repository.deleteById(id);
	}

	public Fornecedor updateById(Long id, FornecedorRequestDTO dto) {

		Fornecedor fornecedorExistente = repository.findById(id)
			.orElseThrow(() -> new RuntimeException("Fornecedor não encontrado"));

		fornecedorExistente.setNome(dto.getNome());
		fornecedorExistente.setTelefone(dto.getTelefone());
		fornecedorExistente.setEmail(dto.getEmail());
		fornecedorExistente.setDocumento(dto.getDocumento());
		//fornecedorExistente.setProdutos(null);

		return repository.save(fornecedorExistente);
	}
}
