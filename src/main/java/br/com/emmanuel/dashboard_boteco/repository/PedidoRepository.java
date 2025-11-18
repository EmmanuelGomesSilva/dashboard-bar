package br.com.emmanuel.dashboard_boteco.repository;

import br.com.emmanuel.dashboard_boteco.model.Cliente;
import br.com.emmanuel.dashboard_boteco.model.Mesa;
import br.com.emmanuel.dashboard_boteco.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    boolean existsByCliente(Cliente cliente);
    boolean existsByMesa(Mesa mesa);
    List<Pedido> findByMesa(Mesa mesa);
}
