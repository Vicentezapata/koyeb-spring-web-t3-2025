package com.example.holamundovscode.entity;
import java.util.Date;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "usuarios") //OPCIONAL
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, length = 12)
    private String rut;
    @Column(nullable = false, length = 100)
    private String nombre;
    @Column(nullable = false, length = 100)
    private String apellido;
     @Column(nullable = false, length = 255)
    private String password;
     @Column(unique = true, nullable = false, length = 150)
    private String email;

    @ManyToMany(fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "usuario_roles",
        joinColumns = @JoinColumn(name = "usuario_id"),
        inverseJoinColumns = @JoinColumn(name = "rol_id")
    )
    private Set<Rol> roles = new HashSet<>();
    
    /**
     * Indica si la cuenta está activa
     * Usuarios inactivos no podrán hacer login
     */
    @Column(nullable = false)
    private boolean activo = true;

    @Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern="dd-MM-yyyy")
    private Date creatAt;
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern="dd-MM-yyyy")
    private Date updateAt;

    @PrePersist
    protected void prePersist() {
        this.creatAt = new Date();
    }
    @PreUpdate
    protected void preUpdate() {
        this.updateAt = new Date();
    }

    /**
     * Constructor sin parámetros (requerido por JPA)
     */
    public Usuario() {
    }

    public Usuario(String nombre, String apellido, String email, String password, Set<Rol> roles) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.password = password;
        this.roles = roles;
        this.activo = true;
    }


    //getter y setter
    public String getRut() {
        return rut;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }


    public Date getCreatAt() {
        return creatAt;
    }

    public Date getUpdateAt() {
        return updateAt;
    }

    public void setRut(String rut) {
        this.rut = rut;
        this.updateAt = new Date();
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
        this.updateAt = new Date();
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
        this.updateAt = new Date();
    }
    public void setPassword(String password) {
        this.password = password;
        this.updateAt = new Date();
    }
    public void setEmail(String email) {
        this.email = email;
        this.updateAt = new Date();
    }
    public void setRol(String rol) {
        this.updateAt = new Date();
    }
    
    //GETTER Y SETTER FALTANTES
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
        this.updateAt = new Date();
    }

    public Set<Rol> getRoles() {
        return roles;
    }
    
    public void setRoles(Set<Rol> roles) {
        this.roles = roles;
        this.updateAt = new Date();
    }
    
    /**
     * Método legacy para compatibilidad con import.sql
     * Retorna el primer rol o null
     */
    public String getRol() {
        if (roles != null && !roles.isEmpty()) {
            return roles.iterator().next().getNombre();
        }
        return null;
    }
    
    /**
     * Método helper para agregar un rol al usuario
     * @param rol Rol a agregar
     */
    public void addRol(Rol rol) {
        this.roles.add(rol);
        rol.getUsuarios().add(this);
    }
    
    /**
     * Método helper para remover un rol del usuario
     * @param rol Rol a remover
     */
    public void removeRol(Rol rol) {
        this.roles.remove(rol);
        rol.getUsuarios().remove(this);
        this.updateAt = new Date();
    }
    
    public boolean isActivo() {
        return activo;
    }
    
    public void setActivo(boolean activo) {
        this.activo = activo;
        this.updateAt = new Date();
    }
    
    /**
     * Obtiene el 'username' para Spring Security
     * En nuestro caso, usamos el email como username
     * @return Email del usuario
     */
    public String getUsername() {
        return this.email;
    }
    
    // ==========================================
    // MÉTODOS OVERRIDE
    // ==========================================
    
    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", email='" + email + '\'' +
                ", activo=" + activo +
                ", roles=" + roles.size() +
                '}';
    }
    

}
