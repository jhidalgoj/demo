package com.hidalgo.aprendizaje.demo.services;

import com.hidalgo.aprendizaje.demo.dto.request.DatosUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CrearUsuarioService {
    @Autowired
    private CrearUsuarioServiceInt crearUsuarioServiceInt;

    public DatosUsuario agregarUsuario(DatosUsuario datosUsuario) {
        return crearUsuarioServiceInt.save(datosUsuario);
    }


}
