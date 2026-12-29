package com.algaworks.algafood_api.api.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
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
import com.algaworks.algafood_api.domain.service.UsuarioService;
import com.algaworks.algafood_api.api.disassembler.UsuarioInputDisassembler;
import com.algaworks.algafood_api.domain.model.Usuario;
import com.algaworks.algafood_api.api.dto.input.SenhaInput;
import com.algaworks.algafood_api.api.dto.input.UsuarioComSenhaInput;

@RequiredArgsConstructor
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    
    private final UsuarioRepository usuarioRepository;

    private final UsuarioService usuarioService;

    private final UsuarioDtoAssembler usuarioDtoAssembler;

    private final UsuarioInputDisassembler usuarioInputDisassembler;

    @GetMapping
    public List<UsuarioDto> listar() {
        return usuarioDtoAssembler.toCollectionDto(usuarioRepository.findAll());
    }

    @GetMapping("/{usuarioId}")
    public UsuarioDto buscar(@PathVariable Long usuarioId) {
        Usuario usuario = usuarioService.buscarOuFalhar(usuarioId);

        return usuarioDtoAssembler.toDto(usuario);
    }

    @PostMapping
	@ResponseStatus(HttpStatus.CREATED)
    public UsuarioDto adicionar(@RequestBody @Valid UsuarioComSenhaInput usuarioComSenhaInput) {

        Usuario usuario = usuarioInputDisassembler.toDomainModel(usuarioComSenhaInput);
        usuario = usuarioService.salvar(usuario);

        return usuarioDtoAssembler.toDto(usuario);
    }

    @PutMapping("/{usuarioId}")
    public UsuarioDto atualizarUsuarioDto(@PathVariable Long usuarioId, @RequestBody @Valid UsuarioInput usuarioInput) {
        Usuario usuarioAtual = usuarioService.buscarOuFalhar(usuarioId);
        usuarioInputDisassembler.copyToDomainModel(usuarioInput, usuarioAtual);
        usuarioAtual = usuarioService.salvar(usuarioAtual);

        return usuarioDtoAssembler.toDto(usuarioAtual);
    }

    @PutMapping("/{usuarioId}/senha")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void alterarSenha(@PathVariable Long usuarioId, @RequestBody @Valid SenhaInput senha) {
        usuarioService.alterarSenha(usuarioId, senha.getSenhaAtual(), senha.getNovaSenha());
        
    }


    


    
    
    

}    