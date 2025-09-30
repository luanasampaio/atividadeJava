package com.example.cadastro_usuario.controller;

import com.example.cadastro_usuario.business.UsuarioService;
import com.example.cadastro_usuario.infrastructure.entitys.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UsuarioController {
    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> salvarProduto(@RequestBody Usuario produto){
        usuarioService.salvarProduto(produto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Usuario> buscarProdutoPorId(@RequestParam Integer id){
        return ResponseEntity.ok(usuarioService.buscarProdutoPorId(id));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarProdutoPorId(@RequestParam Integer id){
        usuarioService.deletarProdutoPorId(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> atualizarProdutoPorId(@RequestParam Integer id,
                                                      @RequestBody Usuario produto){
        usuarioService.atualizarProdutoPorId(id, produto);
        return ResponseEntity.ok().build();
    }
}
