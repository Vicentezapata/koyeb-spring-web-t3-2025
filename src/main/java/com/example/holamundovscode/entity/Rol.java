package com.example.holamundovscode.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

/**
 * Entidad que representa un Rol en el sistema.
 * 
 * Los roles determinan qué acciones puede realizar un usuario:
 * - ROLE_PROFESOR: Acceso completo (crear, editar, eliminar prácticas)
 * - ROLE_ESTUDIANTE: Acceso limitado (solo ver y entregar prácticas)
 * 
 * 📌 Convención de Spring Security:
 * Los nombres de roles DEBEN empezar con "ROLE_"
 * (Spring Security lo añade automáticamente en algunas operaciones)
 * 
 * @author Sistema de Prácticas
 * @version 1.0
 */
@Entity
@Table(name = "roles")
public class Rol {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * Nombre del rol (ROLE_PROFESOR, ROLE_ESTUDIANTE)
     * 
     * ⚠️ Importante: Debe incluir el prefijo "ROLE_"
     * Ejemplos válidos:
     * - ROLE_CLIENTE
     * - ROLE_ADMIN
     */
    @Column(unique = true, nullable = false, length = 50)
    private String nombre;
    
    /**
     * Descripción del rol (opcional)
     * Ejemplo: "Profesor con acceso completo al sistema"
     */
    @Column(length = 200)
    private String descripcion;
    
    /**
     * Relación Many-to-Many inversa con Usuario
     * Un rol puede ser asignado a múltiples usuarios
     * 
     * mappedBy: Indica que la relación está definida en la clase Usuario
     * (en el atributo 'roles' de Usuario)
     */
    @ManyToMany(mappedBy = "roles")
    private Set<Usuario> usuarios = new HashSet<>();
    
    // ==========================================
    // CONSTRUCTORES
    // ==========================================
    
    /**
     * Constructor por defecto (requerido por JPA)
     */
    public Rol() {
    }
    
    /**
     * Constructor con nombre de rol
     * @param nombre Nombre del rol (debe incluir prefijo ROLE_)
     */
    public Rol(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Constructor completo
     * @param nombre Nombre del rol
     * @param descripcion Descripción del rol
     */
    public Rol(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }
    
    // ==========================================
    // GETTERS Y SETTERS
    // ==========================================
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public Set<Usuario> getUsuarios() {
        return usuarios;
    }
    
    public void setUsuarios(Set<Usuario> usuarios) {
        this.usuarios = usuarios;
    }
    
    // ==========================================
    // MÉTODOS OVERRIDE
    // ==========================================
    
    @Override
    public String toString() {
        return "Rol{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
    
    /**
     * Equals basado en el nombre del rol (unique constraint)
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Rol)) return false;
        Rol rol = (Rol) o;
        return nombre != null && nombre.equals(rol.nombre);
    }
    
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
