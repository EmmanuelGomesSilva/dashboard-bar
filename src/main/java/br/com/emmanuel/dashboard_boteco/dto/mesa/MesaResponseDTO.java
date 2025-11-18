package br.com.emmanuel.dashboard_boteco.dto.mesa;

import br.com.emmanuel.dashboard_boteco.enums.StatusMesa;

public record MesaResponseDTO(
        Long id,
        Integer numeroMesa,
        Short quantidadeClientesMesa,
        StatusMesa status

) {}
