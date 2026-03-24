package com.yobi.pe.exceptions;

import jakarta.annotation.Priority;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.time.OffsetDateTime;
import java.time.ZoneId;

@Provider
@Priority(0)
public class DailyQuotaExceptionMapper implements ExceptionMapper<DailyQuotaExeption> {
    public record ErrorResponse(
            String timestamp,
            Integer status,
            String error,
            String message
    ){}

    @Override
    public Response toResponse(DailyQuotaExeption dailyQuotaExeption) {
        var body = new ErrorResponse(
                OffsetDateTime.now(ZoneId.of("America/Lima")).toString(),
                429,
                "Too Many Request",
                dailyQuotaExeption.getMessage()
        );
        return Response.status(429)
                .type(MediaType.APPLICATION_JSON)
                .entity(body)
                .build();
    }
}
