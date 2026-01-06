package com.casasbahia.desafio.vendedores.dto;

import com.casasbahia.desafio.vendedores.domain.enums.TipoContratacao;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateVendedorRequest {

    @NotBlank
    private String nome;

    private String dataNascimento; // yyyy-MM-dd (opcional)

    @NotBlank
    private String documento;

    @NotBlank
    @Email
    private String email;

    @NotNull
    private TipoContratacao tipoContratacao;

    @NotNull
    private Long filialId;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public TipoContratacao getTipoContratacao() { return tipoContratacao; }
    public void setTipoContratacao(TipoContratacao tipoContratacao) { this.tipoContratacao = tipoContratacao; }

    public Long getFilialId() { return filialId; }
    public void setFilialId(Long filialId) { this.filialId = filialId; }
}
