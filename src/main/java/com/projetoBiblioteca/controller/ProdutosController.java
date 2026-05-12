package com.projetoBiblioteca.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoBiblioteca.entity.Produtos;
import com.projetoBiblioteca.service.ProdutosService;

@RestController
@RequestMapping("/produtos")
public class ProdutosController {

    private final ProdutosService produtosService;

    public ProdutosController(ProdutosService produtosService) {
        this.produtosService = produtosService;
    }

    @GetMapping
    public List<Produtos> listarProdutos() {
        return produtosService.listarProdutos();
    }

    @GetMapping("/{id}")
    public Produtos buscarPorId(@PathVariable Long id) {
        return produtosService.buscarPorId(id);
    }

    @PostMapping
    public Produtos salvarProdutos(@RequestBody Produtos produtos) {
        return produtosService.salvarProdutos(produtos);
    }

    @DeleteMapping("/{id}")
    public void deletarProdutos(@PathVariable Long id) {
        produtosService.deletar(id);
    }
}
