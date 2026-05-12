package com.projetoBiblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoBiblioteca.entity.Produtos;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

}
