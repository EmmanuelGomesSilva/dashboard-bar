package br.com.emmanuel.dashboard_boteco.service;

import br.com.emmanuel.dashboard_boteco.dto.cliente.ClienteResponseDTO;
import br.com.emmanuel.dashboard_boteco.dto.cliente.ClienterRequestDTO;

import java.util.List;

public interface ClienteService {

    ClienteResponseDTO criar(ClienterRequestDTO dto);
    ClienteResponseDTO buscarPorId(Long id);
    List<ClienteResponseDTO> listar();
    ClienteResponseDTO atualizar(Long id, ClienterRequestDTO dto);
    void excluir(Long id);
}
