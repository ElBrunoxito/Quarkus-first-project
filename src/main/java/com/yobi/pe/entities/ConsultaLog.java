package com.yobi.pe.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_consulta_log")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ConsultaLog {

    @Id
    @GeneratedValue
    private Long id;
    private BigDecimal sunat;
    private BigDecimal compra;
    private BigDecimal venta;
    private LocalDateTime fecha;
    private String dni;

}
