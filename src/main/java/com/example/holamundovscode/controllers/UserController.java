package com.example.holamundovscode.controllers;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.ArrayList;

import org.springframework.ui.Model;

import com.example.holamundovscode.entity.Pedido;
import com.example.holamundovscode.entity.Usuario;
import com.example.holamundovscode.service.impl.UsuarioServiceImpl;
@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UsuarioServiceImpl usuarioService;
    

    @GetMapping("/profile")
    public String profile() {
        return "user/profile";
    }

    @GetMapping("/settings")
    public String settings() {
        return "user/settings";
    }

    //CRUD de usuarios (Create, Read, Update, Delete)
    //Crear usuario
    @GetMapping("/create")
    public String createUser() {
        return "user/create";
    }
    //Leer usuario
    @GetMapping("/read")
    public String readUser() {
        return "user/read";
    }

    //Listar usuario
    @GetMapping("/list")
    public String listUsers(Model model) {
        List<Usuario> usuarios = usuarioService.findAll();
        /*List<Usuario> usuarios = new ArrayList<>();
        // crea 20 usuarios de ejemplo
        for (int i = 1; i <= 50; i++) {
            String nombre = "Usuario" + i;
            String apellido = "Apellido" + i;
            String password = "pass" + i;
            String email = "usuario" + i + "@example.com";
            String rol = (i % 5 == 0) ? "ADMIN" : "USER";
            usuarios.add(new Usuario(nombre, apellido, password, email, rol));
        }*/
        model.addAttribute("users", usuarios);
        return "user/list";
    }
    //Actualizar usuario
    @GetMapping("/update")
    public String updateUser() {
        return "user/update";
    }
    //Eliminar usuario
    @GetMapping("/delete")
    public String deleteUser() {
        return "user/delete";
    }

    @CrossOrigin(origins = "http://localhost:8100")
    @GetMapping("/json")
    @ResponseBody
    public List<Usuario> listarJson(){
        return usuarioService.findAll();
    }
    


}
