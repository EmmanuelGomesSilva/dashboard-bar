package br.com.emmanuel.dashboard_boteco.dto;

import br.com.emmanuel.dashboard_boteco.model.Item;
import br.com.emmanuel.dashboard_boteco.model.Pedido;

import java.math.BigDecimal;

public record PedidoItemResponseDTO(
        Long id,
        Short quantidade,
        BigDecimal precoUnitario,
        Long pedidoId,
        Long itemId

) {}
