package br.com.emmanuel.dashboard_boteco.dto;

import br.com.emmanuel.dashboard_boteco.enums.CategoriaItem;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ItemRequestDTO(

        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @NotNull(message = "Categoria é obrigatória")
        CategoriaItem categoria,

        @NotNull(message = "Preço é obrigatório")
        @DecimalMin(value = "0.00", message = "Preço não pode ser negativo")
        BigDecimal preco,

        @NotNull(message = "Quantidade em estoque é obrigatória")
        @Min(value = 0, message = "Quantidade mínima é 0")
        @Max(value = 32767, message = "Quantidade máxima é 32767")
        Short quantidadeEmEstoque
) {}
