package com.orquestador.programming.repositorio;

import com.orquestador.programming.OrquestadorService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrquestadorRepositorio extends JpaRepository<OrquestadorService,Long > {
}
