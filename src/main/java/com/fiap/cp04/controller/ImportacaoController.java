package com.fiap.cp04.controller;

import com.fiap.cp04.model.Importacao;
import com.fiap.cp04.service.ImportacaoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class ImportacaoController {

    private final ImportacaoService service;

    public ImportacaoController(ImportacaoService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("importacoes", service.listarTodos());
        model.addAttribute("importacao", new Importacao()); // objeto vazio para novo cadastro
        return "importacoes";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Importacao importacao) {
        if (importacao.getId() != null) {
            // Atualiza somente se o registro existe
            service.buscarPorId(importacao.getId()).ifPresent(existing -> {
                existing.setDescricao(importacao.getDescricao());
                existing.setOrigem(importacao.getOrigem());
                existing.setStatus(importacao.getStatus());
                service.salvar(existing);
            });
        } else {
            service.salvar(importacao);
        }
        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Importacao importacao = service.buscarPorId(id)
                .orElse(new Importacao());
        model.addAttribute("importacao", importacao);
        model.addAttribute("importacoes", service.listarTodos());
        return "importacoes";
    }

    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id) {
        service.deletar(id);
        return "redirect:/";
    }
}
