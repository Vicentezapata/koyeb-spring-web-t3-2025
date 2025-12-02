package com.example.holamundovscode.service.impl;
import com.example.holamundovscode.dao.IUsuarioDao;
import com.example.holamundovscode.entity.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;
import java.util.stream.Collectors;

import com.example.holamundovscode.service.UsuarioService;


import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService,UserDetailsService {
    
    private static final Logger logger = LoggerFactory.getLogger(UsuarioServiceImpl.class);
    
    @Autowired
    private IUsuarioDao usuarioDao;

    @Transactional
    public Usuario save(Usuario usuario) {
        return usuarioDao.save(usuario);
    }

    @Transactional
    public void delete(Long id) {
        usuarioDao.deleteById(id);
    }

    @Transactional
    public Usuario findOne(Long id) {
        return usuarioDao.findById(id).orElse(null);
    }   

    @Transactional
    public List<Usuario> findAll() {
        return (List<Usuario>) usuarioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        logger.info("🔍 Intentando cargar usuario: {}", username);
        
        // Buscar al usuario en la base de datos por email
        Usuario usuario = usuarioDao.findByEmail(username)
            .orElseThrow(() -> {
                logger.error("❌ Usuario NO encontrado: {}", username);
                return new UsernameNotFoundException(
                    "Usuario no encontrado con email: " + username
                );
            });
        
        logger.info("✅ Usuario encontrado: {} (ID: {})", usuario.getEmail(), usuario.getId());
        
        // Verificar si la cuenta está activa
        if (!usuario.isActivo()) {
            logger.error("❌ Cuenta inactiva: {}", username);
            throw new UsernameNotFoundException(
                "La cuenta de " + username + " está desactivada. Contacte al administrador."
            );
        }
        
        // Convertir los roles de nuestra entidad a GrantedAuthority de Spring
        // Spring Security necesita que los permisos implementen GrantedAuthority
        Set<GrantedAuthority> authorities = usuario.getRoles().stream()
            .map(rol -> new SimpleGrantedAuthority(rol.getNombre()))
            .collect(Collectors.toSet());
        
        logger.info("🔐 Roles del usuario {}: {}", username, authorities);
        
        // Si aún no tiene roles, lanzar excepción
        if (authorities.isEmpty()) {
            logger.error("❌ Usuario sin roles: {}", username);
            throw new UsernameNotFoundException(
                "El usuario " + username + " no tiene roles asignados"
            );
        }
        
        logger.info("✅ UserDetails creado exitosamente para: {}", username);
        
        // Devolver un objeto UserDetails que Spring Security entiende
        // Este objeto contiene:
        // - username: identificador único (email)
        // - password: contraseña cifrada (Spring la comparará con la ingresada)
        // - authorities: lista de roles/permisos
        // - flags de estado de la cuenta
        return User.builder()
            .username(usuario.getEmail())
            .password(usuario.getPassword()) // Ya debe estar cifrada con BCrypt
            .authorities(authorities)
            .accountExpired(false)
            .accountLocked(false)
            .credentialsExpired(false)
            .disabled(!usuario.isActivo())
            .build();
    }
    
    /**
     * Método auxiliar para verificar si un usuario existe
     * (puede ser útil en controladores)
     * 
     * @param email Email del usuario
     * @return true si existe, false si no
     */
    public boolean existeUsuario(String email) {
        return usuarioDao.existsByEmail(email);
    }
    
}
