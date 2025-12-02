package com.example.holamundovscode.service;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;

import com.example.holamundovscode.entity.Usuario;

public interface UsuarioService {
    public List<Usuario> findAll();

    public Usuario save(Usuario usuario);

    public Usuario findOne(Long id);

    public void delete(Long id);

    UserDetails loadUserByUsername(String username);
    
} 