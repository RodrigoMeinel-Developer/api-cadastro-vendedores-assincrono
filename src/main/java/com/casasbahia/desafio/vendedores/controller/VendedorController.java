package com.casasbahia.desafio.vendedores.controller;

import com.casasbahia.desafio.vendedores.dto.CreateVendedorAcceptedResponse;
import com.casasbahia.desafio.vendedores.dto.CreateVendedorRequest;
import com.casasbahia.desafio.vendedores.dto.VendedorResponse;
import com.casasbahia.desafio.vendedores.service.VendedorService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendedores")
public class VendedorController {

    private final VendedorService service;

    public VendedorController(VendedorService service) {
        this.service = service;
    }

    @Operation(summary = "Cria vendedor (assíncrono). Retorna recebimento imediato.")
    @PostMapping
    public ResponseEntity<CreateVendedorAcceptedResponse> criar(@Valid @RequestBody CreateVendedorRequest req) {
        var v = service.receberCadastro(req);
        return ResponseEntity.accepted()
                .body(new CreateVendedorAcceptedResponse(v.getMatricula(), v.getStatus().name()));
    }

    @Operation(summary = "Consulta vendedor por matrícula (retorna dados ou erro do processamento)")
    @GetMapping("/{matricula}")
    public ResponseEntity<VendedorResponse> buscar(@PathVariable String matricula) {
        var v = service.buscarPorMatricula(matricula);
        return ResponseEntity.ok(VendedorResponse.of(v));
    }

    @Operation(summary = "Lista vendedores")
    @GetMapping
    public ResponseEntity<List<VendedorResponse>> listar() {
        var list = service.listar().stream().map(VendedorResponse::of).toList();
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Atualiza vendedor (reprocessa assíncrono)")
    @PutMapping("/{matricula}")
    public ResponseEntity<VendedorResponse> atualizar(@PathVariable String matricula,
                                                      @Valid @RequestBody CreateVendedorRequest req) {
        var v = service.atualizar(matricula, req);
        return ResponseEntity.ok(VendedorResponse.of(v));
    }

    @Operation(summary = "Remove vendedor")
    @DeleteMapping("/{matricula}")
    public ResponseEntity<Void> remover(@PathVariable String matricula) {
        service.remover(matricula);
        return ResponseEntity.noContent().build();
    }
}
