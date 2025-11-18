package br.com.emmanuel.dashboard_boteco.service;

import br.com.emmanuel.dashboard_boteco.dto.PedidoItemRequestDTO;
import br.com.emmanuel.dashboard_boteco.dto.PedidoItemResponseDTO;

import java.util.List;

public interface PedidoItemService {

    PedidoItemResponseDTO criar(PedidoItemRequestDTO dto);
    PedidoItemResponseDTO buscarPorId(Long id);
    List<PedidoItemResponseDTO> listar();
    PedidoItemResponseDTO atualizar(Long id, PedidoItemRequestDTO dto);
    void excluir(Long id);
}
