package com.cliente.ms_cliente.repository;

import com.cliente.ms_cliente.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    // Spring entiende que debe buscar por el atributo "rutCli"
    // Usamos Optional porque el cliente puede no existir
    Optional<Cliente> findByRutCli(String rutCli);
}
