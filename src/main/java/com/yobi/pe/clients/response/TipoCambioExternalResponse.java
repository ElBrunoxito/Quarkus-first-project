package com.yobi.pe.clients.response;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TipoCambioExternalResponse(
        BigDecimal compra,
        BigDecimal venta,
        BigDecimal sunat,
        LocalDate fecha
) {
}
