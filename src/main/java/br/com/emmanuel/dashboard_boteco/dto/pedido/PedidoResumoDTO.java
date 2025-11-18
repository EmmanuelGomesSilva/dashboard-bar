package br.com.emmanuel.dashboard_boteco.dto.pedido;

import br.com.emmanuel.dashboard_boteco.enums.StatusPedido;

import java.math.BigDecimal;

public record PedidoResumoDTO(
        Long id,
        StatusPedido status,
        BigDecimal total
) {}
