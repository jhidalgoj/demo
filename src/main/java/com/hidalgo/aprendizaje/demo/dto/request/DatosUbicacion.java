package com.hidalgo.aprendizaje.demo.dto.request;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Tag(name = "DatosUbicacion", description = "DTO para representar los datos de ubicación del cliente")
public class DatosUbicacion {
    private String direccion;
    private int numero;
    private long codigoPostal;

}
