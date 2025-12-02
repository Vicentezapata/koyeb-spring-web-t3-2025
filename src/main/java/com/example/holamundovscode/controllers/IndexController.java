package com.example.holamundovscode.controllers;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class IndexController {
    @GetMapping({"/", "/index", "/home", "/inicio"})
    public String index() {
        return "index";
    }
    @GetMapping({"/login"})
    public String login() {
        //USAR passwordEncoder PARA ENCRIPTAR CONTRASEÑAS
        String password = "password";
        String hashed = BCrypt.hashpw(password, BCrypt.gensalt());
        System.out.println("Password en claro: " + password);
        System.out.println("Password hasheada: " + hashed);
        return "login";
    }
}
