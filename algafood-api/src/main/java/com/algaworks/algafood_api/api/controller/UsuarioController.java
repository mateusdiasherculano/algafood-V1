package com.algaworks.algafood_api.api.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import com.algaworks.algafood_api.api.dto.UsuarioDto;
import com.algaworks.algafood_api.api.dto.input.UsuarioInput;
import jakarta.validation.Valid;
import com.algaworks.algafood_api.api.assembler.UsuarioDtoAssembler;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import com.algaworks.algafood_api.domain.repository.UsuarioRepository;


@RequiredArgsConstructor
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    
    private final UsuarioRepository usuarioRepository;

    private final UsuarioDtoAssembler usuarioDtoAssembler;


    private final UsuarioInput usuarioInput;

    /// repository and service will be added later

    @GetMapping
    public List<UsuarioDto> listar() {
        return usuarioDtoAssembler.toCollectionDto(usuarioRepository.findAll());
    }

    @GetMapping("/id")
    public UsuarioDto buscar(@PathVariable Long id) {
        //Usuario usuario = usuarioRepository.findById(id).orElse(null);

        return usuarioDtoAssembler.toDto(null);
    }

    @PostMapping
    public UsuarioDto adicionar(@RequestBody String entity) {

        /// implementation will be added later

        return usuarioDtoAssembler.toDto(null);
    }


    @PutMapping("/{UsuarioId}")
    public UsuarioDto atualizarUsuarioDto(@PathVariable Long id, @RequestBody @Valid UsuarioInput usuario) {
        /// TODO: process usuario update request
        
        return usuarioDtoAssembler.toDto(null);
    }

    /*@PutMapping("/{UsuarioId}/senha")
    public void alterarSenha(@PathVariable Long id, @RequestBody @Valid SenhaInput senha) {
        /// TODO: process password change request
    }*/


    


    
    
    

}    