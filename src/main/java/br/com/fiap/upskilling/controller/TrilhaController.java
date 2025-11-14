package br.com.fiap.upskilling.controller;

import br.com.fiap.upskilling.dto.TrilhaDTO;
import br.com.fiap.upskilling.model.Trilha;
import br.com.fiap.upskilling.service.TrilhaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trilhas")
@Tag(name = "Trilhas", description = "Gerenciamento de trilhas de aprendizagem")
public class TrilhaController {

    private final TrilhaService service;

    public TrilhaController(TrilhaService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Criar nova trilha")
    public ResponseEntity<Trilha> criar(@Valid @RequestBody TrilhaDTO dto) {
        Trilha trilha = service.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(trilha);
    }

    @GetMapping
    @Operation(summary = "Listar todas as trilhas")
    public ResponseEntity<List<Trilha>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar trilha por ID")
    public ResponseEntity<Trilha> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar trilha")
    public ResponseEntity<Trilha> atualizar(@PathVariable Long id, 
                                           @Valid @RequestBody TrilhaDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar trilha")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}