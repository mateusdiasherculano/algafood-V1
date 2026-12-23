package com.algaworks.algafood_api.domain.repository;
import com.algaworks.algafood_api.domain.model.Grupo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GrupoRepository extends JpaRepository<Grupo, Long> {
    
}
