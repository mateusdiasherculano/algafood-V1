package com.algaworks.algafood_api.domain.service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.algaworks.algafood_api.domain.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import com.algaworks.algafood_api.domain.exception.UsuarioNaoEncontradoException;
import com.algaworks.algafood_api.domain.model.Usuario;
import com.algaworks.algafood_api.domain.exception.NegocioException;

@RequiredArgsConstructor
@Service
public class UsuarioService {
    
private final UsuarioRepository usuarioRepository;


@Transactional
public Usuario salvar(Usuario usuario) {
    return usuarioRepository.save(usuario);
}

@Transactional
public void alterarSenha(Long usuarioId, String senhaAtual, String novaSenha) {
    Usuario usuario = buscarOuFalhar(usuarioId);
    
    if (usuario.senhaNaoCoincideCom(senhaAtual)) {
        throw new NegocioException("Senha atual informada não coincide com a senha do usuário.");
    }
    
    usuario.setSenha(novaSenha);
}

public Usuario buscarOuFalhar(Long id) {
    return usuarioRepository.findById(id)
            .orElseThrow(() -> new UsuarioNaoEncontradoException(id));
}

}
