package com.casasbahia.desafio.vendedores.domain.model;

import com.casasbahia.desafio.vendedores.domain.enums.StatusCadastro;
import com.casasbahia.desafio.vendedores.domain.enums.TipoContratacao;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "vendedores", indexes = {
        @Index(name = "idx_vendedor_matricula", columnList = "matricula", unique = true),
        @Index(name = "idx_vendedor_documento", columnList = "documento")
})
public class Vendedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = true, unique = true, length = 32)
    private String matricula;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(length = 10)
    private String dataNascimento; // yyyy-MM-dd

    @Column(nullable = false, length = 18)
    private String documento;

    @Column(nullable = false, length = 160)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoContratacao tipoContratacao;

    @Column(nullable = false)
    private Long filialId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusCadastro status = StatusCadastro.PENDENTE;

    @Column(length = 500)
    private String erro;

    @Column(nullable = false)
    private LocalDateTime criadoEm = LocalDateTime.now();

    @Column
    private LocalDateTime atualizadoEm;

    @PreUpdate
    public void preUpdate() {
        this.atualizadoEm = LocalDateTime.now();
    }

    public Long getId() { return id; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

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

    public StatusCadastro getStatus() { return status; }
    public void setStatus(StatusCadastro status) { this.status = status; }

    public String getErro() { return erro; }
    public void setErro(String erro) { this.erro = erro; }

    public LocalDateTime getCriadoEm() { return criadoEm; }
    public LocalDateTime getAtualizadoEm() { return atualizadoEm; }
}
