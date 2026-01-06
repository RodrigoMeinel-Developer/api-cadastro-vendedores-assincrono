package com.casasbahia.desafio.vendedores.service;

import com.casasbahia.desafio.vendedores.domain.enums.StatusCadastro;
import com.casasbahia.desafio.vendedores.domain.enums.TipoContratacao;
import com.casasbahia.desafio.vendedores.domain.model.Vendedor;
import com.casasbahia.desafio.vendedores.dto.CreateVendedorRequest;
import com.casasbahia.desafio.vendedores.exception.BusinessException;
import com.casasbahia.desafio.vendedores.integration.filial.FilialClient;
import com.casasbahia.desafio.vendedores.integration.filial.FilialDto;
import com.casasbahia.desafio.vendedores.repository.VendedorRepository;
import com.casasbahia.desafio.vendedores.service.validation.DataValidator;
import com.casasbahia.desafio.vendedores.service.validation.DocumentoValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VendedorService {
    private static final Logger log = LoggerFactory.getLogger(VendedorService.class);

    private final VendedorRepository repo;
    private final FilialClient filialClient;

    public VendedorService(VendedorRepository repo, FilialClient filialClient) {
        this.repo = repo;
        this.filialClient = filialClient;
    }

    @Transactional
    public Vendedor receberCadastro(CreateVendedorRequest req) {
        if (!DataValidator.isValida(req.getDataNascimento())) {
            throw new BusinessException("DATA_NASCIMENTO_INVALIDA", "dataNascimento deve estar no formato yyyy-MM-dd.");
        }

        Vendedor v = new Vendedor();
        v.setNome(req.getNome());
        v.setDataNascimento(req.getDataNascimento());
        v.setDocumento(req.getDocumento());
        v.setEmail(req.getEmail());
        v.setTipoContratacao(req.getTipoContratacao());
        v.setFilialId(req.getFilialId());
        v.setStatus(StatusCadastro.PENDENTE);

        repo.saveAndFlush(v);

        String matricula = gerarMatricula(v.getId(), v.getTipoContratacao());
        v.setMatricula(matricula);

        repo.save(v);

        log.info("Recebido cadastro vendedor matricula={} status={}", matricula, v.getStatus());
        processarCadastroAsync(matricula);

        return v;
    }

    public Vendedor buscarPorMatricula(String matricula) {
        return repo.findByMatricula(matricula)
                .orElseThrow(() -> new BusinessException("NAO_ENCONTRADO", "Vendedor não encontrado."));
    }

    public List<Vendedor> listar() {
        return repo.findAll();
    }

    @Transactional
    public Vendedor atualizar(String matricula, CreateVendedorRequest req) {
        Vendedor v = buscarPorMatricula(matricula);

        if (!DataValidator.isValida(req.getDataNascimento())) {
            throw new BusinessException("DATA_NASCIMENTO_INVALIDA", "dataNascimento deve estar no formato yyyy-MM-dd.");
        }

        v.setNome(req.getNome());
        v.setDataNascimento(req.getDataNascimento());
        v.setDocumento(req.getDocumento());
        v.setEmail(req.getEmail());
        v.setTipoContratacao(req.getTipoContratacao());
        v.setFilialId(req.getFilialId());

        v.setStatus(StatusCadastro.PENDENTE);
        v.setErro(null);
        repo.save(v);

        log.info("Atualização recebida matricula={} -> reprocessando", matricula);
        processarCadastroAsync(matricula);

        return v;
    }

    @Transactional
    public void remover(String matricula) {
        Vendedor v = buscarPorMatricula(matricula);
        repo.delete(v);
        log.info("Removido vendedor matricula={}", matricula);
    }

    private String gerarMatricula(Long id, TipoContratacao tipo) {
        String anoMes = java.time.LocalDate.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMM"));

        String sequencial = String.format("%04d", id);

        // sufixo no final: -CLT, -PJ, -OUT
        return anoMes + sequencial + "-" + tipo.getPrefixo();
    }


    @Async
    @Transactional
    public void processarCadastroAsync(String matricula) {
        Vendedor v = buscarPorMatricula(matricula);
        try {
            validarDocumentoPorTipo(v.getDocumento(), v.getTipoContratacao());
            validarFilial(v.getFilialId());

            v.setStatus(StatusCadastro.PROCESSADO);
            v.setErro(null);
            repo.save(v);

            log.info("Cadastro PROCESSADO matricula={}", matricula);
        } catch (BusinessException e) {
            v.setStatus(StatusCadastro.ERRO);
            v.setErro(e.getMessage());
            repo.save(v);

            log.warn("Cadastro ERRO matricula={} code={}", matricula, e.getCode());
        } catch (Exception e) {
            v.setStatus(StatusCadastro.ERRO);
            v.setErro("Erro inesperado ao processar cadastro.");
            repo.save(v);

            log.error("Erro inesperado matricula={}", matricula, e);
        }
    }

    private void validarDocumentoPorTipo(String documento, TipoContratacao tipo) {
        if (tipo == TipoContratacao.PESSOA_JURIDICA) {
            if (!DocumentoValidator.isCnpjValido(documento)) {
                throw new BusinessException("CNPJ_INVALIDO", "CNPJ inválido para Pessoa Jurídica.");
            }
        } else {
            if (!DocumentoValidator.isCpfValido(documento)) {
                throw new BusinessException("CPF_INVALIDO", "CPF inválido para tipo " + tipo + ".");
            }
        }
    }

    private void validarFilial(Long filialId) {
        FilialDto filial = filialClient.buscarFilial(filialId);
        if (filial == null) throw new BusinessException("FILIAL_NAO_ENCONTRADA", "Filial não encontrada.");
        if (!filial.ativo) throw new BusinessException("FILIAL_INATIVA", "Filial está inativa.");
    }
}
