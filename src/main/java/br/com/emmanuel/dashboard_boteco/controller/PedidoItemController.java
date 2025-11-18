package br.com.emmanuel.dashboard_boteco.controller;

import br.com.emmanuel.dashboard_boteco.dto.PedidoItemRequestDTO;
import br.com.emmanuel.dashboard_boteco.dto.PedidoItemResponseDTO;
import br.com.emmanuel.dashboard_boteco.service.PedidoItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/pedido-items")
public class PedidoItemController {
    private final PedidoItemService pedidoItemService;

    @PostMapping()
    public ResponseEntity<PedidoItemResponseDTO> criarPedidoItem(@RequestBody PedidoItemRequestDTO dto){
        return ResponseEntity.ok(pedidoItemService.criar(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoItemResponseDTO> buscarPedidoItem(@PathVariable Long id){
        return ResponseEntity.ok(pedidoItemService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<PedidoItemResponseDTO>> listarPedidoItems(){
        return ResponseEntity.ok(pedidoItemService.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PedidoItemResponseDTO> atualizarPedidoItem(@PathVariable Long id,
                                                                     @RequestBody PedidoItemRequestDTO dto){
        return ResponseEntity.ok(pedidoItemService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirPedidoItem(@PathVariable Long id){
        pedidoItemService.excluir(id);
        return ResponseEntity.noContent().build();
    }


}
