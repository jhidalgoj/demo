package com.hidalgo.aprendizaje.demo.dto.request;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Tag(name = "DatosTipoCliente", description = "DTO para representar los datos del tipo de cliente")
public class DatosTipoCliente {
    private String tipo;
    private String tipoTrabajo;

}
