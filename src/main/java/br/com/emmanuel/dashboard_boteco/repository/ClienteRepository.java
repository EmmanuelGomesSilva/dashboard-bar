package br.com.emmanuel.dashboard_boteco.repository;

import br.com.emmanuel.dashboard_boteco.model.Cliente;
import br.com.emmanuel.dashboard_boteco.model.Mesa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    boolean existsByMesa(Mesa mesa);

    List<Cliente> findByMesa(Mesa mesa);
}
