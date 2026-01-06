package com.casasbahia.desafio.vendedores.exception;

import java.time.Instant;

public class ApiError {
    public Instant timestamp = Instant.now();
    public String code;
    public String message;

    public ApiError(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
