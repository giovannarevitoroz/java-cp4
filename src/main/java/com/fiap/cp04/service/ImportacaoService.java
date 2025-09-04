package com.fiap.cp04.service;

import com.fiap.cp04.model.Importacao;
import com.fiap.cp04.repository.ImportacaoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ImportacaoService {

    private final ImportacaoRepository repository;

    public ImportacaoService(ImportacaoRepository repository) {
        this.repository = repository;
    }

    public List<Importacao> listarTodos() {
        return repository.findAll();
    }

    public void salvar(Importacao importacao) {
        repository.save(importacao);
    }

    public Optional<Importacao> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
