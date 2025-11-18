package br.com.emmanuel.dashboard_boteco.repository;

import br.com.emmanuel.dashboard_boteco.model.Item;
import br.com.emmanuel.dashboard_boteco.model.Pedido;
import br.com.emmanuel.dashboard_boteco.model.PedidoItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Arrays;
import java.util.List;

public interface PedidoItemRepository extends JpaRepository<PedidoItem, Long> {
    boolean existsByItem(Item item);

    boolean existsByPedido(Pedido pedido);

    List<PedidoItem> findByPedido(Pedido pedido);

}
