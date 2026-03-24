package com.yobi.pe.repositories;

import com.yobi.pe.entities.ConsultaLog;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;
import java.time.LocalDateTime;

@ApplicationScoped
public class ConsultaLogRepository implements PanacheRepositoryBase<ConsultaLog,Long> {

    public Long countByDniAndFecha(String dni, LocalDate fecha){
        var start = fecha.atStartOfDay();
        var end = fecha.plusDays(1).atStartOfDay();
        return count("dni = ?1 and fecha between ?2 and ?3 ",dni,start,end);
    }


}
