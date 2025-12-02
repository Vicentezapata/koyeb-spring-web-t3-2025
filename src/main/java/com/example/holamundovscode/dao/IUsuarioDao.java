package com.example.holamundovscode.dao;
import org.springframework.data.repository.CrudRepository;
import com.example.holamundovscode.entity.Usuario;

import java.util.Optional;


public interface IUsuarioDao extends CrudRepository<Usuario, Long> {
    /**
     * Busca un usuario por su email.
     * 
     * Este método es CRÍTICO para Spring Security:
     * Se usa en el proceso de login para verificar que el usuario existe
     * 
     * @param email Email del usuario (usado como username)
     * @return Optional<Usuario> - Vacío si no existe, lleno si lo encuentra
     * 
     * 🔍 Spring Data JPA genera automáticamente la consulta SQL:
     * SELECT * FROM usuarios WHERE email = ?
     */
    Optional<Usuario> findByEmail(String email);
    
    /**
     * Busca un usuario por su RUT
     * 
     * @param rut RUT del usuario
     * @return Optional<Usuario> - Vacío si no existe, lleno si lo encuentra
     */
    Optional<Usuario> findByRut(String rut);
    
    /**
     * Verifica si existe un usuario con el email dado
     * 
     * @param email Email del usuario
     * @return true si existe, false si no existe
     * 
     * 🔍 SQL generado:
     * SELECT COUNT(*) > 0 FROM usuarios WHERE email = ?
     */
    boolean existsByEmail(String email);
    
    /**
     * Verifica si existe un usuario con el RUT dado
     * 
     * @param rut RUT del usuario
     * @return true si existe, false si no existe
     */
    boolean existsByRut(String rut);

}
