package br.com.emmanuel.dashboard_boteco.dto.cliente;

import br.com.emmanuel.dashboard_boteco.enums.TipoVip;

public record ClienteResponseDTO(
        Long id,
        String nome,
        Byte idade,
        TipoVip tipo,
        Long mesaId,
        String responsavel
) {}
