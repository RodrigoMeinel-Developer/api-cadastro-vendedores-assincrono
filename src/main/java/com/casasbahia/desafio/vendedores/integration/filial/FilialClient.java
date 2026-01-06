package com.casasbahia.desafio.vendedores.integration.filial;

import org.springframework.stereotype.Component;

@Component
public class FilialClient {

    // Stub: considere filial válida se filialId > 0.
    public FilialDto buscarFilial(Long filialId) {
        if (filialId == null || filialId <= 0) return null;

        FilialDto dto = new FilialDto();
        dto.id = filialId;
        dto.ativo = true;
        return dto;
    }
}
