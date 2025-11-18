package br.com.emmanuel.dashboard_boteco.serviceImpl;

import br.com.emmanuel.dashboard_boteco.dto.PedidoItemRequestDTO;
import br.com.emmanuel.dashboard_boteco.dto.PedidoItemResponseDTO;
import br.com.emmanuel.dashboard_boteco.enums.CategoriaItem;
import br.com.emmanuel.dashboard_boteco.exception.BadRequestException;
import br.com.emmanuel.dashboard_boteco.exception.NotFoundException;
import br.com.emmanuel.dashboard_boteco.model.Cliente;
import br.com.emmanuel.dashboard_boteco.model.Item;
import br.com.emmanuel.dashboard_boteco.model.Pedido;
import br.com.emmanuel.dashboard_boteco.model.PedidoItem;
import br.com.emmanuel.dashboard_boteco.repository.ClienteRepository;
import br.com.emmanuel.dashboard_boteco.repository.ItemRepository;
import br.com.emmanuel.dashboard_boteco.repository.PedidoItemRepository;
import br.com.emmanuel.dashboard_boteco.repository.PedidoRepository;
import br.com.emmanuel.dashboard_boteco.service.PedidoItemService;
import br.com.emmanuel.dashboard_boteco.utils.ValidacaoUtil;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class PedidoItemServiceImpl implements PedidoItemService {
    private final PedidoItemRepository pedidoItemRepository;
    private final ItemRepository itemRepository;
    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;

    @Override
    public PedidoItemResponseDTO criar(PedidoItemRequestDTO dto) {

        Cliente cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado"));

        Pedido pedido = pedidoRepository.findById(dto.pedidoId())
                .orElseThrow(() -> new NotFoundException("Pedido não encontrado"));

        Item item = itemRepository.findById(dto.itemId())
                .orElseThrow(() -> new NotFoundException("Item não encontrado"));

        ValidacaoUtil.quantidadeNulaOuNegativa(dto.quantidade(),
                "Quantidade não pode ser nula, negativa e nem igual a zero");

        ValidacaoUtil.BedidaAlcoolica(CategoriaItem.BEBIDA_ALCOOLICA, cliente.getIdade(),
                "Bebidas alcoólicas só podem ser vendidas à maiores de idade com a apresentação do documento de identidade");


        // verifca estoque disponível
        Short estoqueAtual = item.getQuantidadeEmEstoque();
        if (dto.quantidade() > estoqueAtual) {
            throw new BadRequestException("Quantidade solicitada maior que estoque disponível");
        }

        // atualiza estoque do item
        item.setQuantidadeEmEstoque((short) (estoqueAtual - dto.quantidade()));
        itemRepository.save(item);

        // cria pedidoitem
        PedidoItem pedidoItem = new PedidoItem();
        pedidoItem.setPedido(pedido);
        pedidoItem.setItem(item);
        pedidoItem.setPrecoUnitario(item.getPreco());
        pedidoItem.setQuantidade(dto.quantidade());

        PedidoItem salvo = pedidoItemRepository.save(pedidoItem);

        // atualiza valor total do pedido
        BigDecimal total = pedido.getValorTotal().add(
                item.getPreco().multiply(BigDecimal.valueOf(dto.quantidade())));

        pedido.setValorTotal(total);
        pedidoRepository.save(pedido);

        return new PedidoItemResponseDTO(
                salvo.getId(),
                salvo.getQuantidade(),
                salvo.getPrecoUnitario(),
                salvo.getPedido().getId(),
                salvo.getItem().getId()
        );
    }

    @Override
    public PedidoItemResponseDTO buscarPorId(Long id) {
        PedidoItem existente = pedidoItemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido item não encontrado"));

        return new PedidoItemResponseDTO(
                existente.getId(),
                existente.getQuantidade(),
                existente.getPrecoUnitario(),
                existente.getPedido().getId(),
                existente.getItem().getId()
        );
    }

    @Override
    public List<PedidoItemResponseDTO> listar() {
        List<PedidoItem> pedidoItems = pedidoItemRepository.findAll();
        List<PedidoItemResponseDTO> list = new ArrayList<>();

        for (PedidoItem p : pedidoItems) {
            list.add(new PedidoItemResponseDTO(
                    p.getId(),
                    p.getQuantidade(),
                    p.getPrecoUnitario(),
                    p.getPedido().getId(),
                    p.getItem().getId()
            ));
        }
        return list;
    }

    @Override
    public PedidoItemResponseDTO atualizar(Long id, PedidoItemRequestDTO dto) {

        Cliente cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado"));

        PedidoItem existente = pedidoItemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido item não encontrado"));

        Pedido pedido = pedidoRepository.findById(dto.pedidoId())
                .orElseThrow(() -> new NotFoundException("Pedido não encontrado"));

        Item item = itemRepository.findById(dto.itemId())
                .orElseThrow(() -> new RuntimeException("Item não encontrado"));

        ValidacaoUtil.quantidadeNulaOuNegativa(dto.quantidade(),
                "Quantidade não pode ser nula, negativa e nem igual a zero");

        ValidacaoUtil.BedidaAlcoolica(CategoriaItem.BEBIDA_ALCOOLICA, cliente.getIdade(),
                "Bebidas alcoólicas só podem ser vendidas à maiores de idade com a apresentação do documento de identidade");


        short quantidadeAntiga = existente.getQuantidade();

        int estoque = item.getQuantidadeEmEstoque();

        estoque += quantidadeAntiga;

        if (dto.quantidade() > estoque) {
            throw new BadRequestException("Estoque insuficiente para a nova quantidade");
        }

        estoque -= dto.quantidade();

        item.setQuantidadeEmEstoque((short) estoque);
        itemRepository.save(item);

        existente.setItem(item);
        existente.setPedido(pedido);
        existente.setQuantidade(dto.quantidade());
        existente.setPrecoUnitario(item.getPreco());

        PedidoItem salvo = pedidoItemRepository.save(existente);


        BigDecimal novoTotal = pedidoItemRepository.findByPedido(pedido)
                .stream()
                .map(pi -> pi.getPrecoUnitario()
                        .multiply(BigDecimal.valueOf(pi.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        pedido.setValorTotal(novoTotal);
        pedidoRepository.save(pedido);

        return new PedidoItemResponseDTO(
                salvo.getId(),
                salvo.getQuantidade(),
                salvo.getPrecoUnitario(),
                salvo.getPedido().getId(),
                salvo.getItem().getId()
        );
    }

    @Override
    public void excluir(Long id) {
        PedidoItem existente = pedidoItemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido item não encontrado"));
        pedidoItemRepository.delete(existente);

    }
}
