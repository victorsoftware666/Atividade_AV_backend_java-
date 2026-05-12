package com.projetoBiblioteca.service;
	
import java.util.List;

import org.springframework.stereotype.Service;

import com.projetoBiblioteca.entity.Login;
import com.projetoBiblioteca.repository.LoginRepository;
	
	@Service
	public class LoginService {

	    private final LoginRepository loginRepository;

	    public LoginService(LoginRepository loginRepository) {
	        this.loginRepository = loginRepository;
	    }

	    public Login authenticate(String usuario, String password) {
	        Login user = loginRepository.findByUsuario(usuario);

	        if (user != null && user.getSenha().equals(password)) {
	            return user;
	        }
	        return null;
	    }

	    public Login salvarLogin(Login login) {
	        return loginRepository.save(login);
	    }

	    public Login buscarPorId(Long id) {
	        return loginRepository.findById(id).orElse(null);
	    }

	    public List<Login> listarLogins() {
	        return loginRepository.findAll();
	    }

	    public void deletar(Long id) {
	        loginRepository.deleteById(id);
	    }

	    public Login buscarLoginsPorUsuario(String usuario) {
	        return loginRepository.findByUsuario(usuario);
	    }

	}
