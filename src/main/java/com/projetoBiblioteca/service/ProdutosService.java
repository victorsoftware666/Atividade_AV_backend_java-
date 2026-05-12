package com.projetoBiblioteca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.projetoBiblioteca.entity.Produtos;
import com.projetoBiblioteca.repository.ProdutosRepository;

@Service
public class ProdutosService {

    private final ProdutosRepository produtosRepository;

    public ProdutosService(ProdutosRepository produtosRepository) {
        this.produtosRepository = produtosRepository;
    }

    public Produtos salvarProdutos(Produtos produtos) {
        return produtosRepository.save(produtos);
    }

    public List<Produtos> listarProdutos() {
        return produtosRepository.findAll();
    }

    public Produtos buscarPorId(Long id) {
        return produtosRepository.findById(id).orElse(null);
    }

    public void deletar(Long id) {
        produtosRepository.deleteById(id);
    }
}
