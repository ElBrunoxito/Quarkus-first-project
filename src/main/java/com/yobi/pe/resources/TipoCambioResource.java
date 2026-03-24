package com.yobi.pe.resources;

import com.yobi.pe.clients.TipoCambioClient;
import com.yobi.pe.resources.query.TipoCambioQuery;
import com.yobi.pe.services.ConsultaLogService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.time.LocalDate;
import java.time.ZoneId;

@Path("api/v1/tipocambio")
public class TipoCambioResource {

    @Inject
    @RestClient
    TipoCambioClient tipoCambioClient;

    @Inject
    ConsultaLogService consultaLogService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getTipoCambio() {
        return Response.accepted(
                tipoCambioClient.getTipoCambio()
        ).build();
    }

    @Path("internal")
    @GET
    public Response getTipoCambioInternal() {
        return Response.ok(consultaLogService.getAll()).build();
    }

    @Path("validated")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getTipoCambioValidated(@Valid @BeanParam TipoCambioQuery tipoCambioQuery) {
        var tipoCambio = consultaLogService.getByDniAndDate(tipoCambioQuery.dni(), LocalDate.now(ZoneId.of("America/Lima")));
        return Response.ok(tipoCambio).build();
    }

}
