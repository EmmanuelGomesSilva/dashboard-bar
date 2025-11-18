package br.com.emmanuel.dashboard_boteco.repository;

import br.com.emmanuel.dashboard_boteco.model.Mesa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface MesaRepository extends JpaRepository<Mesa, Long> {

    @Query("SELECT MAX(m.numeroMesa) FROM Mesa m")
    Integer findMaxNumeroMesa();
}
