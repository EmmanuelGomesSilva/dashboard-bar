package br.com.emmanuel.dashboard_boteco.serviceImpl;

import br.com.emmanuel.dashboard_boteco.dto.pedido.PedidoRequestDTO;
import br.com.emmanuel.dashboard_boteco.dto.pedido.PedidoResponseDTO;
import br.com.emmanuel.dashboard_boteco.enums.CategoriaItem;
import br.com.emmanuel.dashboard_boteco.exception.BusinessException;
import br.com.emmanuel.dashboard_boteco.exception.NotFoundException;
import br.com.emmanuel.dashboard_boteco.model.Cliente;
import br.com.emmanuel.dashboard_boteco.model.Mesa;
import br.com.emmanuel.dashboard_boteco.model.Pedido;
import br.com.emmanuel.dashboard_boteco.repository.ClienteRepository;
import br.com.emmanuel.dashboard_boteco.repository.MesaRepository;
import br.com.emmanuel.dashboard_boteco.repository.PedidoItemRepository;
import br.com.emmanuel.dashboard_boteco.repository.PedidoRepository;
import br.com.emmanuel.dashboard_boteco.service.PedidoService;
import br.com.emmanuel.dashboard_boteco.utils.ValidacaoUtil;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class PedidoServiceImpl implements PedidoService {
    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final MesaRepository mesaRepository;
    private final PedidoItemRepository pedidoItemRepository;

    @Override
    public PedidoResponseDTO criar(PedidoRequestDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado"));

        Mesa mesa = mesaRepository.findById(dto.mesaId())
                .orElseThrow(() -> new NotFoundException("Mesa não encontrada"));

        ValidacaoUtil.BedidaAlcoolica(CategoriaItem.BEBIDA_ALCOOLICA,
                cliente.getIdade(), "Bebida alcoólica só pode ser vendida a maior de idade com documentação");


        Pedido pedido = new Pedido();

        pedido.setCliente(cliente);
        pedido.setMesa(mesa);
        pedido.setDataPedido(LocalDateTime.now());
        pedido.setValorTotal(BigDecimal.ZERO);

        Pedido salvo = pedidoRepository.save(pedido);

        return new PedidoResponseDTO(
                salvo.getId(),
                salvo.getDataPedido(),
                salvo.getValorTotal(),
                salvo.getCliente().getId(),
                salvo.getMesa().getId()
        );
    }

    @Override
    public PedidoResponseDTO buscarPorId(Long id) {
        Pedido existente = pedidoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido não encontrado"));

        return new PedidoResponseDTO(
                existente.getId(),
                existente.getDataPedido(),
                existente.getValorTotal(),
                existente.getCliente().getId(),
                existente.getMesa().getId()
        );
    }

    @Override
    public List<PedidoResponseDTO> listar() {
        List<Pedido> pedidos = pedidoRepository.findAll();
        List<PedidoResponseDTO> list = new ArrayList<>();

        for (Pedido p : pedidos){
            list.add(new PedidoResponseDTO(
                    p.getId(),
                    p.getDataPedido(),
                    p.getValorTotal(),
                    p.getCliente().getId(),
                    p.getMesa().getId()
            ));
        }
        return list;
    }

    @Override
    public PedidoResponseDTO atualizar(Long id, PedidoRequestDTO dto) {
        Pedido existente = pedidoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido não encontrado"));

        Cliente cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado"));

        Mesa mesa = mesaRepository.findById(dto.mesaId())
                .orElseThrow(() -> new NotFoundException("Mesa não encontrada"));

        ValidacaoUtil.BedidaAlcoolica(CategoriaItem.BEBIDA_ALCOOLICA,
                cliente.getIdade(), "Bebida alcoólica só pode ser vendida a maior de idade com documentação");

        existente.setCliente(cliente);
        existente.setMesa(mesa);
        existente.setDataPedido(LocalDateTime.now());
        existente.setValorTotal(BigDecimal.ZERO);

        Pedido salvo = pedidoRepository.save(existente);


        return new PedidoResponseDTO(
                salvo.getId(),
                salvo.getDataPedido(),
                salvo.getValorTotal(),
                salvo.getCliente().getId(),
                salvo.getMesa().getId()
        );
    }

    @Override
    public void excluir(Long id) {
        Pedido existente = pedidoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido não encontrado"));

        boolean temPedidoItem = pedidoItemRepository.existsByPedido(existente);

        if (temPedidoItem){
            throw new BusinessException("Não pode excluir pedido com itens ativos");
        }

        pedidoRepository.delete(existente);
    }
}
