package com.casasbahia.desafio.vendedores.repository;

import com.casasbahia.desafio.vendedores.domain.model.Vendedor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VendedorRepository extends JpaRepository<Vendedor, Long> {
    Optional<Vendedor> findByMatricula(String matricula);
    boolean existsByMatricula(String matricula);
}
