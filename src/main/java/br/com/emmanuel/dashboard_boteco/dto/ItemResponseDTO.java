package br.com.emmanuel.dashboard_boteco.dto;

import br.com.emmanuel.dashboard_boteco.enums.CategoriaItem;

public record ItemResponseDTO(
        Long id,
        String nome,
        CategoriaItem categoria,
        Short quantidadeEmEstoque


) {}
