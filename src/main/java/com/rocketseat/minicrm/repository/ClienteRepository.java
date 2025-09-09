package com.rocketseat.minicrm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rocketseat.minicrm.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
