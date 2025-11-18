package br.com.emmanuel.dashboard_boteco.dto.pedido;

import br.com.emmanuel.dashboard_boteco.dto.PedidoItemRequestDTO;

import java.util.List;

public record PedidoRequestDTO(

        Long clienteId,
        Long mesaId,
        List<PedidoItemRequestDTO> itens

) {}
