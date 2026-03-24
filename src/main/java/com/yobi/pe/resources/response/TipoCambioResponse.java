package com.yobi.pe.resources.response;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record TipoCambioResponse (

        BigDecimal compra,
        BigDecimal venta
){
}
