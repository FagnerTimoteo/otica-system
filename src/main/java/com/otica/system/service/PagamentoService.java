package com.otica.system.service;

import com.otica.system.DTO.request.PagamentoRequestDTO;
import com.otica.system.model.Pedido;
import com.otica.system.model.StatusPagamento;
import com.otica.system.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.otica.system.model.Pagamento;
import com.otica.system.repository.PagamentoRepository;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PagamentoService {
	
	@Autowired
	private PagamentoRepository pagamentoRepository;

	@Autowired
	private PedidoRepository pedidoRepository;

	public Pagamento save(PagamentoRequestDTO dto) {
		Pedido pedido = pedidoRepository.findById(dto.getPedidoId()).orElseThrow(
			() -> new RuntimeException("Pedido não encontrado"));

		Pagamento pagamento = new Pagamento();

		pagamento.setPedido(pedido);
		pagamento.setMetodo(dto.getTipo());
		pagamento.setValor(dto.getValor());
		pagamento.setDataCriacao(LocalDateTime.now());
		pagamento.setStatus(StatusPagamento.PENDENTE);

		List<Pagamento> pagamentos = new ArrayList<>();

		pagamentos.add(pagamento);

		pedido.setPagamento(pagamentos);

		return pagamentoRepository.save(pagamento);
	}
	
	public Pagamento findById(Long id) {
		return pagamentoRepository.findById(id)
			.orElseThrow(() -> new RuntimeException("Pagamento não encontrado"));
	}
}


