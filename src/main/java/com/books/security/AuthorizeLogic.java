package com.books.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AuthorizeLogic {

    public boolean hasAccess(String path) {
        boolean result = false;

        // Aquí defines los roles permitidos por cada acción (puedes ajustarlo luego)
        String methodRole = switch (path) {
            case "findAll" -> "ADMIN";
            case "findById", "getById" -> "ADMIN,USUARIO";
            default -> "ROOT";
        };

        String[] methodRoles = methodRole.split(",");

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        log.info("Usuario autenticado: " + auth.getName());

        for (GrantedAuthority ga : auth.getAuthorities()) {
            String roleUser = ga.getAuthority();
            log.info("Rol detectado: " + roleUser);

            for (String role : methodRoles) {
                if (roleUser.equalsIgnoreCase(role.trim())) {
                    result = true;
                    break;
                }
            }
        }

        return result;
    }
}

