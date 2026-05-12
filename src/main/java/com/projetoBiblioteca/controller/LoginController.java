package com.projetoBiblioteca.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoBiblioteca.entity.Login;
import com.projetoBiblioteca.service.LoginService;

@RestController
@RequestMapping("/login")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping
    public List<Login> listarLogins() {
        return loginService.listarLogins();
    }

    @GetMapping("/{id}")
    public Login buscarPorId(@PathVariable Long id) {
        return loginService.buscarPorId(id);
    }

    @PostMapping("/register")
    public Login salvarLogin(@RequestBody Login login) {
        return loginService.salvarLogin(login);
    }

    @DeleteMapping("/{id}")
    public void deletarLogin(@PathVariable Long id) {
        loginService.deletar(id);
    }
    
    @PostMapping("/auth")
    public ResponseEntity<Login> authenticate(@RequestBody Login loginDetails) {
        Login authenticatedUser = loginService.authenticate(loginDetails.getUsuario(), loginDetails.getSenha());

        if (authenticatedUser != null) {
            // Retorna 200 OK com os dados do usuário (sem a senha) se a autenticação for
            // bem-sucedida
            authenticatedUser.setSenha(null); // Nunca retorne a senha para o front-end
            return ResponseEntity.ok(authenticatedUser);
        }
        // Retorna 401 Unauthorized se as credenciais estiverem incorretas
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
}


