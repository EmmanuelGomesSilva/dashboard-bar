package br.com.emmanuel.dashboard_boteco.controller;

import br.com.emmanuel.dashboard_boteco.dto.mesa.MesaDetalhadaDTO;
import br.com.emmanuel.dashboard_boteco.dto.mesa.MesaRequestDTO;
import br.com.emmanuel.dashboard_boteco.dto.mesa.MesaResponseDTO;
import br.com.emmanuel.dashboard_boteco.service.MesaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/mesas")
public class MesaController {
    private final MesaService mesaService;

    @PostMapping
    public ResponseEntity<MesaResponseDTO> criar(@RequestBody @Valid MesaRequestDTO dto){
        MesaResponseDTO mesaNova = mesaService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(mesaNova);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MesaResponseDTO> buscarPorId(@PathVariable Long id){
        MesaResponseDTO response = mesaService.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<MesaResponseDTO>> listar(){
        List<MesaResponseDTO> response = mesaService.listar();
        return ResponseEntity.ok(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<MesaResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid MesaRequestDTO dto){
        MesaResponseDTO response = mesaService.atualizar(id, dto);
        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        mesaService.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/detalhada")
    public ResponseEntity<MesaDetalhadaDTO> detalhada(@PathVariable Long id){
        return ResponseEntity.ok(mesaService.buscarDetalhada(id));
    }
}
