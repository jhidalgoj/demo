package com.hidalgo.aprendizaje.demo.services;

import com.hidalgo.aprendizaje.demo.dto.request.DatosUsuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CrearUsuarioServiceInt extends JpaRepository<DatosUsuario, Long> {
}
