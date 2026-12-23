package com.algaworks.algafood_api.api.dto.input;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GrupoInput {
    
    private Long id;

    @NotBlank
    private String nome;

}
