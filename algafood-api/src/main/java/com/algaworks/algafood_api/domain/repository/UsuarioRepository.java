package com.algaworks.algafood_api.domain.repository;
import com.algaworks.algafood_api.domain.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
}
