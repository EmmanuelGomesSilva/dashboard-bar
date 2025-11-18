package br.com.emmanuel.dashboard_boteco.controller;

import br.com.emmanuel.dashboard_boteco.dto.ItemRequestDTO;
import br.com.emmanuel.dashboard_boteco.dto.ItemResponseDTO;
import br.com.emmanuel.dashboard_boteco.service.ItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/itens")
public class ItemController {
    private final ItemService service;

    @PostMapping
    public ResponseEntity<ItemResponseDTO> criar(@RequestBody @Valid ItemRequestDTO dto){
        ItemResponseDTO response = service.criar(dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> buscarPorId(@PathVariable Long id){
        ItemResponseDTO response = service.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ItemResponseDTO>> listar(){
        List<ItemResponseDTO> response =service.listar();
        return ResponseEntity.ok(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid ItemRequestDTO dto){
        ItemResponseDTO response =service.atualizar(id, dto);
        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
