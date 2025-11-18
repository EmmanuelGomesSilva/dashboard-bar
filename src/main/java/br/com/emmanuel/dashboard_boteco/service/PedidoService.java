package br.com.emmanuel.dashboard_boteco.service;

import br.com.emmanuel.dashboard_boteco.dto.pedido.PedidoRequestDTO;
import br.com.emmanuel.dashboard_boteco.dto.pedido.PedidoResponseDTO;

import java.util.List;

public interface PedidoService {

    PedidoResponseDTO criar(PedidoRequestDTO dto);
    PedidoResponseDTO buscarPorId(Long id);
    List<PedidoResponseDTO> listar();
    PedidoResponseDTO atualizar(Long id, PedidoRequestDTO dto);
    void excluir(Long id);
}
