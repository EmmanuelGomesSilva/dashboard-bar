package br.com.emmanuel.dashboard_boteco.service;

import br.com.emmanuel.dashboard_boteco.dto.ItemRequestDTO;
import br.com.emmanuel.dashboard_boteco.dto.ItemResponseDTO;

import java.util.List;

public interface ItemService {

    ItemResponseDTO criar(ItemRequestDTO dto);
    ItemResponseDTO buscarPorId(Long id);
    List<ItemResponseDTO> listar();
    ItemResponseDTO atualizar(Long id, ItemRequestDTO dto);
    void excluir(Long id);
}
