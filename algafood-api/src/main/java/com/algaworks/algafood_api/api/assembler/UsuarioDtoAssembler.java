package com.algaworks.algafood_api.api.assembler;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.algaworks.algafood_api.api.dto.UsuarioDto;
import com.algaworks.algafood_api.domain.model.Usuario;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class UsuarioDtoAssembler {
    
    @Autowired
    private ModelMapper modelMapper;

    public UsuarioDtoAssembler(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }


    public UsuarioDto toDto(Usuario usuario) {
        return modelMapper.map(usuario, UsuarioDto.class);
    }

    public List<UsuarioDto> toCollectionDto(List<Usuario> usuarios) {
        return usuarios.stream()
                .map(usuario -> toDto(usuario))
                .collect(Collectors.toList());
    }
}
