package br.com.emmanuel.dashboard_boteco.serviceImpl;

import br.com.emmanuel.dashboard_boteco.dto.ItemRequestDTO;
import br.com.emmanuel.dashboard_boteco.dto.ItemResponseDTO;
import br.com.emmanuel.dashboard_boteco.exception.BusinessException;
import br.com.emmanuel.dashboard_boteco.exception.NotFoundException;
import br.com.emmanuel.dashboard_boteco.model.Item;
import br.com.emmanuel.dashboard_boteco.repository.ItemRepository;
import br.com.emmanuel.dashboard_boteco.repository.PedidoItemRepository;
import br.com.emmanuel.dashboard_boteco.service.ItemService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;
    private final PedidoItemRepository pedidoItemRepository;

    @Override
    public ItemResponseDTO criar(ItemRequestDTO dto) {

        Item item = new Item();

        item.setNome(dto.nome());
        item.setCategoria(dto.categoria());
        item.setPreco(dto.preco());
        item.setQuantidadeEmEstoque(dto.quantidadeEmEstoque());

        Item salvo = itemRepository.save(item);

        return new ItemResponseDTO(
                salvo.getId(),
                salvo.getNome(),
                salvo.getCategoria(),
                salvo.getQuantidadeEmEstoque()
        );
    }

    @Override
    public ItemResponseDTO buscarPorId(Long id) {
        Item existente = itemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Item não encontrado"));
        return new ItemResponseDTO(
                existente.getId(),
                existente.getNome(),
                existente.getCategoria(),
                existente.getQuantidadeEmEstoque()
        );
    }

    @Override
    public List<ItemResponseDTO> listar() {
        List<Item> itens = itemRepository.findAll();
        List<ItemResponseDTO> list = new ArrayList<>();

        for (Item i : itens){
            list.add(new ItemResponseDTO(
                    i.getId(),
                    i.getNome(),
                    i.getCategoria(),
                    i.getQuantidadeEmEstoque()
            ));
        }
        return list;
    }

    @Override
    public ItemResponseDTO atualizar(Long id, ItemRequestDTO dto) {
        Item existente = itemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Item não encontrado"));

        existente.setNome(dto.nome());
        existente.setCategoria(dto.categoria());
        existente.setPreco(dto.preco());
        existente.setQuantidadeEmEstoque(dto.quantidadeEmEstoque());

        Item salvo = itemRepository.save(existente);

        return new ItemResponseDTO(
                salvo.getId(),
                salvo.getNome(),
                salvo.getCategoria(),
                salvo.getQuantidadeEmEstoque()
        );
    }

    @Override
    public void excluir(Long id) {
        Item existente = itemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Item não encontrado"));

        boolean temItem = pedidoItemRepository.existsByItem(existente);
        if (temItem){
            throw new BusinessException("Não é possível remover item, tem vinculo a um pedido");
        }
        itemRepository.delete(existente);

    }
}
