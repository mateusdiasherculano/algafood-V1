package com.algaworks.algafood_api.api.assembler;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.algaworks.algafood_api.api.dto.GrupoDto;
import com.algaworks.algafood_api.domain.model.Grupo;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class GrupoDtoAssembler {
    
    @Autowired
    private ModelMapper modelMapper;

    public GrupoDtoAssembler(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }


    public GrupoDto toDto(Grupo grupo) {
        return modelMapper.map(grupo, GrupoDto.class);
    }

    public List<GrupoDto> toCollectionDto(List<Grupo> grupos) {
        return grupos.stream()
                .map(grupo -> toDto(grupo))
                .collect(Collectors.toList());
    }

}
