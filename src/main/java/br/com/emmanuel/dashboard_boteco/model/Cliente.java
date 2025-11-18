package br.com.emmanuel.dashboard_boteco.model;

import br.com.emmanuel.dashboard_boteco.enums.TipoVip;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "clientes")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String nome;
    private Byte idade;

    @Enumerated(EnumType.STRING)
    private TipoVip tipo = TipoVip.NORMAL;

    @ManyToOne
    @JoinColumn(name = "mesa_id")
    @JsonIgnore
    private Mesa mesa;


    private String responsavel;


}
