package br.com.emmanuel.dashboard_boteco.dto.mesa;

import br.com.emmanuel.dashboard_boteco.dto.cliente.ClienteResumoDTO;
import br.com.emmanuel.dashboard_boteco.dto.pedido.PedidoResumoDTO;
import br.com.emmanuel.dashboard_boteco.enums.StatusMesa;

import java.math.BigDecimal;
import java.util.List;

public record MesaDetalhadaDTO(
        Long id,
        Short quantidadeClientesMesa,
        StatusMesa status,
        List<ClienteResumoDTO> clientes,
        List<PedidoResumoDTO> pedidos,
        BigDecimal valotTotal
) {}
