package br.com.emmanuel.dashboard_boteco.model;

import br.com.emmanuel.dashboard_boteco.enums.StatusMesa;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "mesas")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Mesa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private Integer numeroMesa;

    @Column(nullable = false)
    private Short quantidadeClientesMesa;

    @Enumerated(EnumType.STRING)
    private StatusMesa status = StatusMesa.LIVRE;

}
