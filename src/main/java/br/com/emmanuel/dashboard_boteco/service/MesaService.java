package br.com.emmanuel.dashboard_boteco.service;

import br.com.emmanuel.dashboard_boteco.dto.mesa.MesaDetalhadaDTO;
import br.com.emmanuel.dashboard_boteco.dto.mesa.MesaRequestDTO;
import br.com.emmanuel.dashboard_boteco.dto.mesa.MesaResponseDTO;

import java.util.List;

public interface MesaService {

    MesaResponseDTO criar(MesaRequestDTO dto);
    MesaResponseDTO buscarPorId(Long id);
    List<MesaResponseDTO> listar();
    MesaResponseDTO atualizar(Long id, MesaRequestDTO dto);
    void excluir(Long id);
    MesaDetalhadaDTO buscarDetalhada(Long id);

}
