package com.yobi.pe.resources.query;

import jakarta.validation.constraints.NotBlank;
import jakarta.ws.rs.QueryParam;
import lombok.Builder;

@Builder
public record TipoCambioQuery (
        @QueryParam("dni")
        @NotBlank(message = "El campo dni es obligatorio")
        String dni
){
}
