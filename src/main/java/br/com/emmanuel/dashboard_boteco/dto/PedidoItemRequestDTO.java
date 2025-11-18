package br.com.emmanuel.dashboard_boteco.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;


public record PedidoItemRequestDTO(

        Long clienteId,
        Long pedidoId,
        Long itemId,

        @NotNull(message = "Quantidade é obrigatória")
        @Min(value = 1)
        @Max(32000)
        Short quantidade


){}
