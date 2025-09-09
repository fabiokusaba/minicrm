package com.rocketseat.minicrm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rocketseat.minicrm.model.Contato;

public interface ContatoRepository extends JpaRepository<Contato, Long> {

}
