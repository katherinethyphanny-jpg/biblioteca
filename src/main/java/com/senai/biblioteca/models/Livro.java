package com.senai.biblioteca.models;

public record Livro(Long id, String titulo, String autor, String editora, Integer ano, String categoria, String status) {
}
