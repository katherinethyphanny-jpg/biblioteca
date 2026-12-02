package com.senai.biblioteca;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class LivroControllerTest {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void paginaInicialRetorna200() throws Exception {
        mockMvc.perform(get("/")).andExpect(status().isOk());
    }

    @Test
    void listagemRetornaListaE200() throws Exception {
        mockMvc.perform(get("/livros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(1));
    }

    @Test
    void cadastroRetorna201() throws Exception {
        mockMvc.perform(post("/livros/cadastrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"titulo\":\"Banco de Dados para Iniciantes\",\"autor\":\"Maria Souza\",\"editora\":\"EduTech\",\"ano\":2023,\"categoria\":\"Informatica\",\"status\":\"Disponivel\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.titulo").value("Banco de Dados para Iniciantes"))
                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void consultaPorIdRetornaLivro() throws Exception {
        mockMvc.perform(get("/livros/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.titulo").value("Redes de Computadores"));
    }

    @Test
    void atualizacaoAlteraInformacoes() throws Exception {
        mockMvc.perform(put("/livros/alterar/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"titulo\":\"Banco de Dados Essencial\",\"autor\":\"Maria Souza\",\"editora\":\"EduTech\",\"ano\":2024,\"categoria\":\"Banco de Dados\",\"status\":\"Emprestado\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Banco de Dados Essencial"))
                .andExpect(jsonPath("$.status").value("Emprestado"));

        mockMvc.perform(get("/livros/1"))
                .andExpect(jsonPath("$.ano").value(2024));
    }

    @Test
    void livroInexistenteRetorna404() throws Exception {
        mockMvc.perform(get("/livros/9999")).andExpect(status().isNotFound());
    }

    @Test
    void alterarLivroInexistenteRetorna404() throws Exception {
        mockMvc.perform(put("/livros/alterar/9999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"titulo\":\"X\",\"autor\":\"Y\",\"editora\":\"Z\",\"ano\":2020,\"categoria\":\"C\",\"status\":\"Disponivel\"}"))
                .andExpect(status().isNotFound());
    }

    @Test
    void documentacaoRetornaEndpoints() throws Exception {
        mockMvc.perform(get("/documentacao"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.endpoints").isArray())
                .andExpect(jsonPath("$.endpoints[1]").value("/livros"));
    }
}
