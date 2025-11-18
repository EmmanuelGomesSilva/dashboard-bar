package br.com.emmanuel.dashboard_boteco.serviceImpl;

import br.com.emmanuel.dashboard_boteco.dto.cliente.ClienteResponseDTO;
import br.com.emmanuel.dashboard_boteco.dto.cliente.ClienterRequestDTO;
import br.com.emmanuel.dashboard_boteco.exception.BusinessException;
import br.com.emmanuel.dashboard_boteco.exception.NotFoundException;
import br.com.emmanuel.dashboard_boteco.model.Cliente;
import br.com.emmanuel.dashboard_boteco.model.Mesa;
import br.com.emmanuel.dashboard_boteco.repository.ClienteRepository;
import br.com.emmanuel.dashboard_boteco.repository.MesaRepository;
import br.com.emmanuel.dashboard_boteco.repository.PedidoRepository;
import br.com.emmanuel.dashboard_boteco.service.ClienteService;
import br.com.emmanuel.dashboard_boteco.utils.ValidacaoUtil;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class ClienteServiceImpl implements ClienteService {
    private final ClienteRepository repository;
    private final MesaRepository mesaRepository;
    private final PedidoRepository pedidoRepository;

    @Override
    public ClienteResponseDTO criar(ClienterRequestDTO dto) {

        ValidacaoUtil.maiorIdade(dto.idade(),
                dto.responsavel(), "Menores de idade precisam informar o nome do  responsável.");

        Cliente cliente = new Cliente();

        if (dto.mesaId() != null){
            Mesa mesa = mesaRepository.findById(dto.mesaId())
                    .orElseThrow(() -> new RuntimeException("Mesa não encontrada"));
            cliente.setMesa(mesa);
        }

        cliente.setNome(dto.nome());
        cliente.setIdade(dto.idade());
        cliente.setTipo(dto.tipo());

        cliente.setResponsavel(dto.responsavel());

        Cliente salvo = repository.save(cliente);

        Long mesaId = salvo.getMesa() != null ? salvo.getMesa().getId() : null;

        return new ClienteResponseDTO(
                salvo.getId(),
                salvo.getNome(),
                salvo.getIdade(),
                salvo.getTipo(),
                mesaId,
                salvo.getResponsavel()
        );
    }

    @Override
    public ClienteResponseDTO buscarPorId(Long id) {
        Cliente existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não existe"));

        Long mesaId = existente.getMesa() != null ? existente.getMesa().getId() : null;

        return new ClienteResponseDTO(
                existente.getId(),
                existente.getNome(),
                existente.getIdade(),
                existente.getTipo(),
                mesaId,
                existente.getResponsavel()
        );
    }

    @Override
    public List<ClienteResponseDTO> listar() {
        List<Cliente> clientes = repository.findAll();
        List<ClienteResponseDTO> list = new ArrayList<>();
        for (Cliente c : clientes){
            Long mesaId = c.getMesa() != null ? c.getMesa().getId() : null;
            list.add(new ClienteResponseDTO(
                    c.getId(),
                    c.getNome(),
                    c.getIdade(),
                    c.getTipo(),
                    mesaId,
                    c.getResponsavel()
            ));
        }
         return list;
    }

    @Override
    public ClienteResponseDTO atualizar(Long id, ClienterRequestDTO dto) {

        Cliente existente = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado"));

        if (dto.idade() < 18 && dto.responsavel() == null){
            throw new BusinessException("Menores de 18 anos precisam informar um responsável (Pai/Mãe).");
        }

        if (dto.mesaId() != null){
            Mesa mesa = mesaRepository.findById(dto.mesaId())
                    .orElseThrow(() -> new NotFoundException("Mesa não encontrada"));
            existente.setMesa(mesa);
        }


        existente.setNome(dto.nome());
        existente.setIdade(dto.idade());
        existente.setTipo(dto.tipo());
        existente.setResponsavel(dto.responsavel());

        Cliente salvo = repository.save(existente);

        Long mesaId = existente.getMesa() != null ? existente.getMesa().getId() : null;


        return new ClienteResponseDTO(
                salvo.getId(),
                salvo.getNome(),
                salvo.getIdade(),
                salvo.getTipo(),
                mesaId,
                salvo.getResponsavel()
        );
    }

    @Override
    public void excluir(Long id) {
        Cliente existente = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Cliente não existe"));

        boolean temPedido = pedidoRepository.existsByCliente(existente);

        if (temPedido){
            throw new BusinessException("Não pode excluir cliente com pedido ativo");
        }
        repository.delete(existente);

    }
}
