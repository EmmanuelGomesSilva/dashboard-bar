package br.com.emmanuel.dashboard_boteco.model;

import br.com.emmanuel.dashboard_boteco.enums.CategoriaItem;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "itens")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private CategoriaItem categoria = CategoriaItem.BEBIDA;


    private String nome;
    private BigDecimal preco = BigDecimal.ZERO;
    private Short quantidadeEmEstoque;
}
