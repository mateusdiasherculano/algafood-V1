package com.algaworks.algafood_api.api.controller;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.algaworks.algafood_api.domain.service.GrupoService;
import com.algaworks.algafood_api.api.disassembler.GrupoInputDisassembler;
import jakarta.validation.Valid;
import com.algaworks.algafood_api.domain.model.Grupo;
import com.algaworks.algafood_api.domain.repository.GrupoRepository;
import com.algaworks.algafood_api.api.assembler.GrupoDtoAssembler;
import com.algaworks.algafood_api.api.dto.GrupoDto;
import com.algaworks.algafood_api.api.dto.input.GrupoInput;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping(value = "/grupos")
@RequiredArgsConstructor
public class GrupoController {
    

    private final GrupoRepository grupoRepository;

    private final GrupoService grupoService;

    private final GrupoInputDisassembler grupoInputDisassembler;

    private final GrupoDtoAssembler grupoDtoAssembler;

    @GetMapping
    public List<GrupoDto> listar() {
        return grupoDtoAssembler.toCollectionDto(grupoRepository.findAll());
    }

    @GetMapping("/{id}")
    public GrupoDto buscar(@PathVariable Long id) {
        Grupo grupo = grupoService.buscarOuFalhar(id);

        return grupoDtoAssembler.toDto(grupo);
    }

    @PostMapping
	@ResponseStatus(HttpStatus.CREATED)
    public GrupoDto adicionar(@RequestBody @Valid GrupoInput grupoInput) {
        Grupo grupo = grupoInputDisassembler.toDomainObject(grupoInput);

        return grupoDtoAssembler.toDto(grupoService.salvar(grupo));
        
    }

    @PutMapping("/{GrupoId}")
    public GrupoDto atualizar(@PathVariable Long id, @RequestBody @Valid GrupoInput grupoInput) {
        Grupo grupoAtual = grupoService.buscarOuFalhar(id);
        grupoInputDisassembler.copyToDomainObject(grupoInput, grupoAtual);

        Grupo grupoAtualizado = grupoService.salvar(grupoAtual);
        
        return grupoDtoAssembler.toDto(grupoAtualizado);
    }

    @DeleteMapping("/{grupoId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long grupoId) {
        grupoService.excluir(grupoId);

    }    






    
    
}
