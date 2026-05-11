package com.dylan.cruz.microservicio_maual.cliente.repository;

import com.dylan.cruz.microservicio_maual.cliente.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, UUID> {
}
