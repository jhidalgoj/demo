package com.hidalgo.aprendizaje.demo.controller;

import com.hidalgo.aprendizaje.demo.dto.request.DatosUsuario;
import com.hidalgo.aprendizaje.demo.services.CrearUsuarioService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@CrossOrigin(
        origins = "http://localhost:8080", // origen permitido (ej: Angular frontend)
        methods = {RequestMethod.GET, RequestMethod.POST , RequestMethod.PUT}, // métodos permitidos
        allowedHeaders = "*", // headers permitidos
        maxAge = 3600 // cache de preflight en segundos
)

@RequestMapping("/session")
public class MantenedorController {

    @Autowired
    private CrearUsuarioService crearUsuarioService;

    private static final Logger logger = LoggerFactory.getLogger(MantenedorController.class);

    @Operation(method = "Post", tags = "Crear Usuario",
            summary = "Crear Usuario")
    @Tag(name = "Creacion de Usuario", description = "Permite la creacion de un usuario en BBDD")
    @PostMapping("/crear")
    public ResponseEntity<DatosUsuario> agregarUsuario(@RequestBody DatosUsuario datosUsuario) {

        logger.info("Creando usuario nombre: {}", datosUsuario.getNombre());
        logger.info("Creando usuario rut: {}", datosUsuario.getRut());
        logger.info("Creando usuario telefono: {}", datosUsuario.getTelefono());
        DatosUsuario usuarioCreado = crearUsuarioService.agregarUsuario(datosUsuario);
        logger.info("Usuario creado: {}", usuarioCreado);

        return ResponseEntity.ok(usuarioCreado); // Ensure a ResponseEntity is returned

    }


}
