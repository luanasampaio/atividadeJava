package com.example.cadastro_usuario.business;

import com.example.cadastro_usuario.infrastructure.entitys.Usuario;
import com.example.cadastro_usuario.infrastructure.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void salvarProduto(Usuario produto){
        repository.saveAndFlush(produto);
    }

    public Usuario buscarProdutoPorId(Integer id){
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Id não encontrado")
        );
    }

    public void deletarProdutoPorId(Integer id){
        repository.deleteById(id);
    }

    public void atualizarProdutoPorId(Integer id, Usuario usuario){
        Usuario produtoEntity = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Produto não encontrado")
        );
        Usuario produtoAtualizado = Usuario.builder()
                .valor(usuario.getValor() != null ? usuario.getValor():
                        produtoEntity.getValor())
                .nome(usuario.getNome() != null ? usuario.getNome():
                        produtoEntity.getNome())
                .id(produtoEntity.getId())
                .build();

        repository.saveAndFlush(produtoAtualizado);
    }
}
