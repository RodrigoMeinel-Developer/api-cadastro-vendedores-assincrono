package com.casasbahia.desafio.vendedores.domain.enums;

public enum TipoContratacao {
    CLT("CLT"),
    PESSOA_JURIDICA("PJ"),
    OUTSOURCING("OUT");

    private final String prefixo;

    TipoContratacao(String prefixo) {
        this.prefixo = prefixo;
    }

    public String getPrefixo() {
        return prefixo;
    }
}
