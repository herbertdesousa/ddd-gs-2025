package br.com.fiap.upskilling.service;

import br.com.fiap.upskilling.dto.TrilhaDTO;
import br.com.fiap.upskilling.exception.ResourceNotFoundException;
import br.com.fiap.upskilling.model.Trilha;
import br.com.fiap.upskilling.repository.TrilhaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrilhaService {

    private final TrilhaRepository repository;

    public TrilhaService(TrilhaRepository repository) {
        this.repository = repository;
    }

    public Trilha criar(TrilhaDTO dto) {
        Trilha trilha = new Trilha(
            dto.getTitulo(),
            dto.getDescricao(),
            dto.getCargaHoraria(),
            dto.getNivel(),
            dto.getCategoria()
        );
        return repository.save(trilha);
    }

    public List<Trilha> listarTodas() {
        return repository.findAll();
    }

    public Trilha buscarPorId(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Trilha não encontrada com id: " + id));
    }

    public Trilha atualizar(Long id, TrilhaDTO dto) {
        Trilha trilha = buscarPorId(id);
        trilha.setTitulo(dto.getTitulo());
        trilha.setDescricao(dto.getDescricao());
        trilha.setCargaHoraria(dto.getCargaHoraria());
        trilha.setNivel(dto.getNivel());
        trilha.setCategoria(dto.getCategoria());
        return repository.save(trilha);
    }

    public void deletar(Long id) {
        Trilha trilha = buscarPorId(id);
        repository.delete(trilha);
    }
}