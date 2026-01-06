package com.casasbahia.desafio.vendedores.dto;

import com.casasbahia.desafio.vendedores.domain.enums.StatusCadastro;
import com.casasbahia.desafio.vendedores.domain.enums.TipoContratacao;
import com.casasbahia.desafio.vendedores.domain.model.Vendedor;

public class VendedorResponse {
    public String matricula;
    public String nome;
    public String dataNascimento;
    public String documento;
    public String email;
    public TipoContratacao tipoContratacao;
    public Long filialId;
    public StatusCadastro status;
    public String erro;

    public static VendedorResponse of(Vendedor v) {
        VendedorResponse r = new VendedorResponse();
        r.matricula = v.getMatricula();
        r.nome = v.getNome();
        r.dataNascimento = v.getDataNascimento();
        r.documento = v.getDocumento();
        r.email = v.getEmail();
        r.tipoContratacao = v.getTipoContratacao();
        r.filialId = v.getFilialId();
        r.status = v.getStatus();
        r.erro = v.getErro();
        return r;
    }
}
