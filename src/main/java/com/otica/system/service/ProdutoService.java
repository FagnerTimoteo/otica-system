package com.otica.system.service;

import com.otica.system.DTO.request.ProdutoRequestDTO;
import com.otica.system.model.Fornecedor;
import com.otica.system.repository.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.otica.system.model.Produto;
import com.otica.system.repository.ProdutoRepository;

@Service
public class ProdutoService {
	
	@Autowired
	private ProdutoRepository produtoRepository;

	@Autowired
	private FornecedorRepository fornecedorRepository;
	
	public Produto save(ProdutoRequestDTO dto) {

		Fornecedor fornecedor = fornecedorRepository.findById(dto.getFornecedorId())
			.orElseThrow(() -> new RuntimeException("Fornecedor não encontrado"));

		Produto produto = new Produto();

		produto.setFornecedor(fornecedor);
		produto.setNome(dto.getNome());
		produto.setPrecoVenda(dto.getPrecoVenda());
		produto.setPrecoCusto(dto.getPrecoCusto());
		produto.setQuantidadeEstoque(dto.getQuantidadeEstoque());
		produto.setSku(dto.getSku());
		produto.setAtivo(true);
		produto.setTipo(dto.getTipo());
		produto.setFornecedor(fornecedor);

		return produtoRepository.save(produto);
	}
	
	public Produto findById(Long id) {
		return produtoRepository.findById(id)
			.orElseThrow(() -> new RuntimeException("Produto não encontrado"));
	}
	
	public void deleteById(Long id) {
		produtoRepository.deleteById(id);
	}

	public Produto updateById(Long id, ProdutoRequestDTO dto) {

		Produto produtoExistente = produtoRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Produto não encontrado"));

		Fornecedor fornecedor = fornecedorRepository.findById(dto.getFornecedorId())
				.orElseThrow(() -> new RuntimeException("Fornecedor não encontrado"));

		produtoExistente.setNome(dto.getNome());
		produtoExistente.setPrecoVenda(dto.getPrecoVenda());
		produtoExistente.setPrecoCusto(dto.getPrecoCusto());
		produtoExistente.setQuantidadeEstoque(dto.getQuantidadeEstoque());
		produtoExistente.setSku(dto.getSku());
		produtoExistente.setTipo(dto.getTipo());
		produtoExistente.setFornecedor(fornecedor);

		return produtoRepository.save(produtoExistente);
	}
}
