package com.yobi.pe.services;

import com.yobi.pe.clients.TipoCambioClient;
import com.yobi.pe.clients.response.TipoCambioExternalResponse;
import com.yobi.pe.entities.ConsultaLog;
import com.yobi.pe.exceptions.DailyQuotaExeption;
import com.yobi.pe.repositories.ConsultaLogRepository;
import com.yobi.pe.resources.response.TipoCambioResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@ApplicationScoped
public class ConsultaLogService {
    @Inject
    @RestClient
    TipoCambioClient tipoCambioClient;

    @Inject
    ConsultaLogRepository consultaLogRepository;
    public List<ConsultaLog> getAll(){
        return consultaLogRepository.listAll();
    }

    @Transactional
    public TipoCambioResponse getByDniAndDate(String dni, LocalDate date){
        Long totalUsado = consultaLogRepository.countByDniAndFecha( dni, date);

        TipoCambioExternalResponse tipoCambioExternalResponse = tipoCambioClient.getTipoCambio();

        if(totalUsado < 10){
            consultaLogRepository.persist(
                    ConsultaLog.builder()
                            .dni(dni)
                            .fecha(LocalDateTime.now(ZoneId.of("America/Lima")))
                            .compra(tipoCambioExternalResponse.compra())
                            .venta(tipoCambioExternalResponse.venta())
                            .sunat(tipoCambioExternalResponse.sunat())
                            .build()
            );
            return TipoCambioResponse.builder()
                    .compra(tipoCambioExternalResponse.compra())
                    .venta(tipoCambioExternalResponse.venta())
                    .build();
        }else{
            throw new DailyQuotaExeption(dni,date);
        }
    }
}
