package com.example.holamundovscode.config;

import com.example.holamundovscode.service.UsuarioService;
import com.example.holamundovscode.service.impl.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuración de Seguridad para Spring Boot 3.4+
 * 
 * ⚠️ IMPORTANTE: Esta clase NO extiende WebSecurityConfigurerAdapter
 * (ese patrón fue deprecado en Spring Security 5.7 y eliminado en 6.0)
 * 
 * Conceptos Clave para Estudiantes:
 * - SecurityFilterChain: Cadena de filtros que procesa cada petición HTTP
 * - Stateful Authentication: Usamos sesiones (JSESSIONID) en lugar de tokens JWT
 * - CSRF Protection: Habilitado por defecto, requiere tokens en formularios POST
 * - BCrypt: Algoritmo de cifrado de contraseñas de una sola vía
 * 
 * 📚 Analogía: Esta clase es el "portero de la discoteca"
 * - Decide quién puede entrar (autenticación)
 * - Decide a qué áreas puede acceder cada persona (autorización)
 * - Verifica que no haya falsificaciones (CSRF)
 * 
 * @author Sistema de Prácticas
 * @version 1.0 - Spring Boot 3.4+ / Spring Security 6
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    private final UsuarioServiceImpl userDetailsService;
    
    /**
     * Constructor con inyección de dependencias
     * Spring automáticamente inyecta CustomUserDetailsService
     */
    public SecurityConfig(UsuarioServiceImpl userDetailsService) {
        this.userDetailsService = userDetailsService;
    }
    
    /**
     * Bean para cifrar contraseñas con BCrypt.
     * 
     * BCrypt es un algoritmo de cifrado de una sola vía:
     * - Puedes convertir "miContraseña123" a "$2a$10$..."
     * - PERO NO puedes hacer el proceso inverso
     * 
     * Esto protege las contraseñas incluso si alguien roba la base de datos.
     * 
     * Ejemplo de uso en controladores:
     * <pre>
     * {@code
     * @Autowired
     * private PasswordEncoder passwordEncoder;
     * 
     * String passwordCifrada = passwordEncoder.encode("admin123");
     * // Resultado: $2a$10$N9qo8uLOickgx2ZMRZoMyeIOR.k7...
     * }
     * </pre>
     * 
     * @return PasswordEncoder configurado con BCrypt (10 rondas)
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        // 10 rondas de hashing (2^10 = 1024 iteraciones)
        // Más rondas = más seguro pero más lento
        return new BCryptPasswordEncoder(10);
    }
    
    /**
     * Proveedor de autenticación que conecta:
     * - CustomUserDetailsService (carga usuarios de BD)
     * - PasswordEncoder (compara contraseñas cifradas)
     * 
     * @return DaoAuthenticationProvider configurado
     */
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
    
    /**
     * Authentication Manager para procesar autenticaciones
     * (Requerido por Spring Security 6)
     * 
     * @param authConfig Configuración de autenticación
     * @return AuthenticationManager
     * @throws Exception Si hay error en la configuración
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
    
    /**
     * Cadena de Filtros de Seguridad (Security Filter Chain).
     * 
     * Este es el corazón de la configuración. Aquí definimos:
     * 1. Qué rutas son públicas (sin login)
     * 2. Qué rutas requieren roles específicos
     * 3. Configuración del formulario de login personalizado
     * 4. Configuración del logout
     * 5. Protección CSRF
     * 
     * 📌 Para Estudiantes:
     * Piensen en esto como las reglas de entrada a diferentes áreas:
     * - El lobby (recursos estáticos) es público
     * - La recepción (login) es pública
     * - Las oficinas (rutas protegidas) requieren credenciales
     * - La sala VIP (/admin) solo para gerentes (PROFESOR)
     * 
     * @param http Objeto HttpSecurity para configurar la seguridad
     * @return SecurityFilterChain configurado
     * @throws Exception si hay errores de configuración
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
            // ==========================================
            // AUTORIZACIÓN: ¿Quién puede acceder a qué?
            // ==========================================
            .authorizeHttpRequests(auth -> auth
                // 1. RECURSOS ESTÁTICOS: Acceso público (CSS, JS, imágenes)
                //    ⚠️ CRÍTICO: Sin esto, la página de login se verá sin estilos
                //    Explicación: Los archivos CSS/JS no requieren autenticación
                .requestMatchers(
                    "/css/**", 
                    "/js/**", 
                    "/images/**", 
                    "/webjars/**",
                    "/favicon.ico",
                    "/error"
                ).permitAll()
                
                // 2. RUTAS PÚBLICAS: Login y registro accesibles sin autenticación
                //    Explicación: Los usuarios deben poder ver la página de login
                //    sin haber iniciado sesión (obvio, ¿no?)
                .requestMatchers("/", "/login", "/registro", "/home").permitAll()
                
                // 3. RUTAS DE ADMINISTRACIÓN: Solo para usuarios con rol ADMIN
                //    🔐 Esto es la seguridad REAL (no solo ocultar botones en HTML)
                //    hasRole() automáticamente añade el prefijo "ROLE_"
                //    Entonces "ADMIN" se convierte en "ROLE_ADMIN"
                .requestMatchers("/pedidos/**", "/pedidos/delete/**").hasRole("ADMIN")
                
                // 4. RUTAS DE CLIENTES: Solo para usuarios con rol CLIENTE
                .requestMatchers("/pedidos/**").hasRole("VENDEDOR")
                
                // 5. TODAS LAS DEMÁS RUTAS: Requieren estar autenticado
                //    (Puede ser ADMIN o CLIENTE, pero debe haber iniciado sesión)
                .anyRequest().authenticated()
            )
            
            // ==========================================
            // AUTENTICACIÓN: ¿Cómo inician sesión?
            // ==========================================
            .formLogin(login -> login
                // Página personalizada de login (nuestra plantilla Thymeleaf)
                // Si no ponemos esto, Spring muestra su formulario feo por defecto
                .loginPage("/login")
                
                // URL donde Spring procesará el formulario (POST /login)
                // Esta URL la maneja Spring automáticamente, NO necesitas crear un controlador
                // Por defecto espera parámetros: username y password
                .loginProcessingUrl("/login")
                
                // Parámetros del formulario (si quieres usar nombres diferentes)
                // Por defecto son "username" y "password"
                .usernameParameter("username") // Debe coincidir con el name del input HTML
                .passwordParameter("password") // Debe coincidir con el name del input HTML
                
                // Redirigir después de login exitoso
                // El "true" fuerza la redirección siempre a /
                // Si fuera "false", volvería a la página que intentó acceder antes
                .defaultSuccessUrl("/", true)
                
                // Redirigir si falla el login
                // El parámetro "error=true" permite mostrar un mensaje en la vista
                .failureUrl("/login?error=true")
                
                // Permitir acceso a la página de login sin autenticación
                .permitAll()
            )
            
            // ==========================================
            // LOGOUT: ¿Cómo cierran sesión?
            // ==========================================
            .logout(logout -> logout
                // URL para cerrar sesión (GET o POST /logout)
                // Spring Security maneja esto automáticamente
                .logoutUrl("/logout")
                
                // Página a donde redirigir después del logout
                .logoutSuccessUrl("/login?logout=true")
                
                // Invalida la sesión HTTP (destruye JSESSIONID)
                // Esto borra toda la información de sesión del servidor
                .invalidateHttpSession(true)
                
                // Borra las cookies de autenticación del navegador
                .deleteCookies("JSESSIONID")
                
                // Permitir acceso al logout sin autenticación
                .permitAll()
            )
            
            // ==========================================
            // CSRF: Protección contra falsificación de peticiones
            // ==========================================
            // ⚠️ HABILITADO POR DEFECTO - NO deshabilitarlo en producción
            //
            // ¿Qué es CSRF?
            // Un sitio malicioso engaña al navegador para enviar una petición
            // usando la sesión activa del usuario.
            //
            // Analogía: Es como si alguien falsificara tu firma en un cheque.
            // El banco (Spring) necesita verificar que realmente tú firmaste.
            //
            // Solución: Spring inyecta un token secreto en cada formulario.
            // Requiere que TODOS los formularios POST usen th:action en Thymeleaf
            //
            // ✅ CORRECTO:   <form th:action="@{/guardar}" method="post">
            // ❌ INCORRECTO: <form action="/guardar" method="post">
            //
            // El token se inyecta automáticamente como:
            // <input type="hidden" name="_csrf" value="token-aleatorio">
            //
            // Si intentas enviar un formulario sin el token, obtendrás:
            // HTTP 403 Forbidden
            
            // Si necesitas deshabilitarlo (SOLO PARA PRUEBAS LOCALES):
            // .csrf(csrf -> csrf.disable())
            
            .build();
    }
}
