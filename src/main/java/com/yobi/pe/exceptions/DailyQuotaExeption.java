package com.yobi.pe.exceptions;

import lombok.Getter;

import java.time.LocalDate;

@Getter
public class DailyQuotaExeption extends RuntimeException{
    private final String dni;
    private final LocalDate date;

    public DailyQuotaExeption(String dni, LocalDate date) {
        super("Se ha superado el limite de para " + dni + " el dia " + date);
        this.dni = dni;
        this.date = date;
    }
}
