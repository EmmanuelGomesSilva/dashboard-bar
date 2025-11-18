package br.com.emmanuel.dashboard_boteco.serviceImpl;

import br.com.emmanuel.dashboard_boteco.dto.cliente.ClienteResumoDTO;
import br.com.emmanuel.dashboard_boteco.dto.mesa.MesaDetalhadaDTO;
import br.com.emmanuel.dashboard_boteco.dto.mesa.MesaRequestDTO;
import br.com.emmanuel.dashboard_boteco.dto.mesa.MesaResponseDTO;
import br.com.emmanuel.dashboard_boteco.dto.pedido.PedidoResumoDTO;
import br.com.emmanuel.dashboard_boteco.enums.StatusMesa;
import br.com.emmanuel.dashboard_boteco.exception.BusinessException;
import br.com.emmanuel.dashboard_boteco.exception.NotFoundException;
import br.com.emmanuel.dashboard_boteco.model.Mesa;
import br.com.emmanuel.dashboard_boteco.repository.ClienteRepository;
import br.com.emmanuel.dashboard_boteco.repository.MesaRepository;
import br.com.emmanuel.dashboard_boteco.repository.PedidoRepository;
import br.com.emmanuel.dashboard_boteco.service.MesaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class MesaServiceImpl implements MesaService {
    private final MesaRepository mesaRepository;
    private final ClienteRepository clienteRepository;
    private final PedidoRepository pedidoRepository;

    @Override
    public MesaResponseDTO criar(MesaRequestDTO dto) {

        Integer ultimoNumero = mesaRepository.findMaxNumeroMesa();

        int novoNumero = (ultimoNumero == null ? 1 : ultimoNumero + 1);

        Mesa mesa = new Mesa();
        mesa.setNumeroMesa(novoNumero);
        mesa.setQuantidadeClientesMesa(dto.quantidadeClientesMesa());
        mesa.setStatus(StatusMesa.LIVRE);

        Mesa salva = mesaRepository.save(mesa);

        return new MesaResponseDTO(
                salva.getId(),
                salva.getNumeroMesa(),
                salva.getQuantidadeClientesMesa(),
                salva.getStatus()
        );
    }

    @Override
    public MesaResponseDTO buscarPorId(Long id) {
        Mesa existente = mesaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Mesa não existe"));

        return new MesaResponseDTO(
                existente.getId(),
                existente.getNumeroMesa(),
                existente.getQuantidadeClientesMesa(),
                existente.getStatus()
        );
    }

    @Override
    public List<MesaResponseDTO> listar() {
        List<Mesa> mesas = mesaRepository.findAll();
        List<MesaResponseDTO> list = new ArrayList<>();

        for (Mesa m : mesas){
            list.add(new MesaResponseDTO(
                    m.getId(),
                    m.getNumeroMesa(),
                    m.getQuantidadeClientesMesa(),
                    m.getStatus()
            ));
        }
        return list;
    }

    @Override
    public MesaResponseDTO atualizar(Long id, MesaRequestDTO dto) {

        Mesa existente = mesaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Mesa não encontrada"));

        if (existente.getStatus() == StatusMesa.OCUPADA){
            throw new BusinessException("Não é possível editar mesa ocupada");
        }

        existente.setQuantidadeClientesMesa(dto.quantidadeClientesMesa());

        Mesa salva = mesaRepository.save(existente);

        return new MesaResponseDTO(
                salva.getId(),
                salva.getNumeroMesa(),
                salva.getQuantidadeClientesMesa(),
                salva.getStatus()
        );
    }

    @Override
    public void excluir(Long id) {
        Mesa existente = mesaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Mesa não encontrada"));

       if (existente.getStatus() == StatusMesa.OCUPADA){
           throw new BusinessException("Não é possível excluir mesa ocupada");
       }
        mesaRepository.delete(existente);

    }

    @Override
    public MesaDetalhadaDTO buscarDetalhada(Long id) {
        Mesa mesa = mesaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Mesa não encontrada"));

        List<ClienteResumoDTO> clientes = clienteRepository.findByMesa(mesa)
                .stream()
                .map(c -> new ClienteResumoDTO(c.getId(), c.getNome()))
                .toList();

        List<PedidoResumoDTO> pedidos = pedidoRepository.findByMesa(mesa)
                .stream()
                .map(p -> new PedidoResumoDTO(
                        p.getId(),
                        p.getStatus(),
                        p.getValorTotal()
                ))
                .toList();


        BigDecimal valorTotal = pedidos.stream()
                .map(PedidoResumoDTO::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add);



        return new MesaDetalhadaDTO(
                mesa.getId(),
                mesa.getQuantidadeClientesMesa(),
                mesa.getStatus(),
                clientes,
                pedidos,
                valorTotal
        );
    }

}

