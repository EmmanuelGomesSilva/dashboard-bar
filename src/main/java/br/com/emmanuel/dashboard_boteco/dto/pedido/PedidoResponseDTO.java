package br.com.emmanuel.dashboard_boteco.dto.pedido;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PedidoResponseDTO(
        Long id,
        LocalDateTime dataPedido,
        BigDecimal valorTotal,
        Long clienteId,
        Long mesaId


) {}
