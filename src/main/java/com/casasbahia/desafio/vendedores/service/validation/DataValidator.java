package com.casasbahia.desafio.vendedores.service.validation;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DataValidator {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static boolean isValida(String data) {
        if (data == null || data.isBlank()) return true;
        try {
            LocalDate.parse(data, FMT);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
