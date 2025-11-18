package br.com.emmanuel.dashboard_boteco.controller;

import br.com.emmanuel.dashboard_boteco.dto.cliente.ClienteResponseDTO;
import br.com.emmanuel.dashboard_boteco.dto.cliente.ClienterRequestDTO;
import br.com.emmanuel.dashboard_boteco.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService service;

    @PostMapping
    public ResponseEntity<ClienteResponseDTO> criar(@RequestBody @Valid ClienterRequestDTO dto){
       ClienteResponseDTO response = service.criar(dto);
       return ResponseEntity.ok(response);
   }

   @GetMapping("/{id}")
   public ResponseEntity<ClienteResponseDTO> buscarPorId(@PathVariable Long id){
       ClienteResponseDTO response = service.buscarPorId(id);
       return ResponseEntity.ok(response);
   }

   @GetMapping
   public ResponseEntity<List<ClienteResponseDTO>> listar(){
       List<ClienteResponseDTO> response = service.listar();
       return ResponseEntity.ok(response);

   }

   @PutMapping("/{id}")
   public ResponseEntity<ClienteResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid ClienterRequestDTO dto){
       ClienteResponseDTO response = service.atualizar(id, dto);
       return ResponseEntity.ok(response);

   }

   @DeleteMapping("/{id}")
   public ResponseEntity<Void> excluir(@PathVariable Long id){
       service.excluir(id);
       return ResponseEntity.noContent().build();
   }
}
