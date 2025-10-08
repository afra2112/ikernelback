package com.ikernel.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ikernel.config.enums.RolesEnum;
import com.ikernel.entity.Usuario;
import com.ikernel.repository.UsuarioRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
public class CustomSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    UsuarioRepository usuarioRepository;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {

        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("application/json");

        Map<String, Object> respondeBody = new HashMap<>();
        respondeBody.put("mensaje", "Login exitoso");
        respondeBody.put("usuario", authentication.getName());
        respondeBody.put("rol", authentication.getAuthorities());

        new ObjectMapper().writeValue(response.getOutputStream(), respondeBody);
    }
}
