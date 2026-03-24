package com.yobi.pe.clients;

import com.yobi.pe.clients.response.TipoCambioExternalResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;


@Path("/tipo-cambio")
@RegisterRestClient(configKey = "eapi-tipo-cambio")
public interface TipoCambioClient {

    @GET
    @Path("/today.json")
    TipoCambioExternalResponse getTipoCambio();

}
