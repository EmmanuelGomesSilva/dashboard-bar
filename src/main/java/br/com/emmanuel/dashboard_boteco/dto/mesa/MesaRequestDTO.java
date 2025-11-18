package br.com.emmanuel.dashboard_boteco.dto.mesa;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record MesaRequestDTO(

        @Min(1)
        @Max(20)
        Short quantidadeClientesMesa

) {}
