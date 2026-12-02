package com.senai.biblioteca.controller;

import com.senai.biblioteca.models.Livro;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class LivroController {

    private final Map<Long, Livro> livros = new ConcurrentSkipListMap<>();
    private final AtomicLong seq = new AtomicLong();

    public LivroController() {
        adicionar(new Livro(null, "Introdução à Programação", "João Silva", "Tech Books", 2022, "Tecnologia", "Disponível"));
        adicionar(new Livro(null, "Redes de Computadores", "Carlos Mendes", "Net Books", 2021, "Redes", "Disponível"));
    }

    private Livro adicionar(Livro l) {
        long id = seq.incrementAndGet();
        Livro novo = new Livro(id, l.titulo(), l.autor(), l.editora(), l.ano(), l.categoria(), l.status());
        livros.put(id, novo);
        return novo;
    }

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of("mensagem", "Bem-vindo ao sistema de gerenciamento da Biblioteca CloudTech Solutions");
    }

    @GetMapping("/livros")
    public List<Livro> listar() {
        return new ArrayList<>(livros.values());
    }

    @GetMapping("/livros/{id}")
    public ResponseEntity<Livro> buscarPorId(@PathVariable Long id) {
        Livro l = livros.get(id);
        return l == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(l);
    }

    @PostMapping("/livros/cadastrar")
    public ResponseEntity<Livro> cadastrar(@RequestBody Livro corpo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adicionar(corpo));
    }

    @PutMapping("/livros/alterar/{id}")
    public ResponseEntity<Livro> alterar(@PathVariable Long id, @RequestBody Livro corpo) {
        if (!livros.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        Livro atualizado = new Livro(id, corpo.titulo(), corpo.autor(), corpo.editora(), corpo.ano(), corpo.categoria(), corpo.status());
        livros.put(id, atualizado);
        return ResponseEntity.ok(atualizado);
    }

    @GetMapping("/documentacao")
    public Map<String, List<String>> documentacao() {
        return Map.of("endpoints", List.of("/", "/livros", "/livros/cadastrar", "/livros/alterar/{id}", "/livros/{id}", "/documentacao"));
    }
}
