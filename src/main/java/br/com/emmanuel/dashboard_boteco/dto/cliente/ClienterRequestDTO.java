package br.com.emmanuel.dashboard_boteco.dto.cliente;

import br.com.emmanuel.dashboard_boteco.enums.TipoVip;
import jakarta.validation.constraints.*;


public record ClienterRequestDTO(

        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @NotNull(message = "Idade é obrigatório")
        @Min(value = 15, message = "Idade mínima é 15")
        @Max(value = 127, message = "Idade máxima é 127")
        Byte idade,

        @NotNull(message = "Tipo de cliente é obrigatório")
        TipoVip tipo,

        @NotNull(message = "ID da mesa é obrigatório")
        Long  mesaId,
        String responsavel

) {}
