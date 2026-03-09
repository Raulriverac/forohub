package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.domain.usuario.DatosAutenticacionUsuario;
import com.aluracursos.forohub.domain.usuario.Usuario;
import com.aluracursos.forohub.infra.security.TokenService;
import com.aluracursos.forohub.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public String login(@RequestBody DatosAutenticacionUsuario datos){

        Usuario usuario = repository.findByLogin(datos.login());

        if(usuario == null || !usuario.getClave().equals(datos.clave())){
            throw new RuntimeException("Credenciales incorrectas");
        }

        return tokenService.generarToken(usuario);
    }
}