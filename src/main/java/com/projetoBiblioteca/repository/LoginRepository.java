package com.projetoBiblioteca.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoBiblioteca.entity.Login;

public interface LoginRepository extends JpaRepository<Login, Long>{
	Login findByUsuario(String usuario);
}
