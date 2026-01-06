package com.casasbahia.desafio.vendedores.dto;

public class CreateVendedorAcceptedResponse {
    public String matricula;
    public String status;

    public CreateVendedorAcceptedResponse(String matricula, String status) {
        this.matricula = matricula;
        this.status = status;
    }
}
