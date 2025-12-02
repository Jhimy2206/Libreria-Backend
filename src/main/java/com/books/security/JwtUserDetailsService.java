package com.books.security;

import com.books.model.Usuario;
import com.books.model.Rol; // Importar Rol para mayor claridad
import com.books.repository.IUsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections; // Importar Collections

@Service
@RequiredArgsConstructor
public class JwtUserDetailsService implements UserDetailsService {

    private final IUsuarioRepository repo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        // Buscar usuario por email (asumiendo que repo.findOneByEmail(email) retorna el Usuario)
        Usuario usuario = repo.findOneByEmail(email);

        if (usuario == null) {
            throw new UsernameNotFoundException("Email no encontrado: " + email);
        }

        // -------------------------------------------------------------
        // **INICIO DE LA ADAPTACIÓN**
        // -------------------------------------------------------------

        // 1. Obtener el único objeto Rol
        Rol rol = usuario.getRol(); // Asumiendo que el getter se llama getRol()

        // 2. Verificar si el rol es nulo
        if (rol == null) {
            // Manejar caso donde el usuario no tiene rol asignado
            throw new UsernameNotFoundException("El usuario con email " + email + " no tiene un rol asignado.");
        }

        // 3. Crear una lista de GrantedAuthority con el único rol
        List<GrantedAuthority> roles = new ArrayList<>();
        roles.add(new SimpleGrantedAuthority(rol.getNombre())); // Usamos getNombre() para obtener el nombre del rol (ej: ADMIN)

        // -------------------------------------------------------------
        // **FIN DE LA ADAPTACIÓN**
        // -------------------------------------------------------------

        // Retornar objeto User de Spring Security
        return new org.springframework.security.core.userdetails.User(
                usuario.getEmail(),
                usuario.getPassword(),
                roles
        );
    }
}