package com.seuprojeto.literatura.service;

import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.seuprojeto.literalura.model.Filme;
import com.seuprojeto.literalura.repository.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
git init

@Service
public class FilmeService {

    @Autowired
    private FilmeRepository repository;

    private final String API_KEY = "sua_api_key";
    private final String URL = "https://www.omdbapi.com/?t=%s&apikey=" + API_KEY;

    public Filme buscarFilme(String titulo) {
        RestTemplate restTemplate = new RestTemplate();
        String url = String.format(URL, titulo.replace(" ", "+"));
        String json = restTemplate.getForObject(url, String.class);

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode node = mapper.readTree(json);

            Filme filme = new Filme();
            filme.setTitulo(node.get("Title").asText());
            filme.setDiretor(node.get("Director").asText());
            filme.setAno(node.get("Year").asText());
            filme.setGenero(node.get("Genre").asText());
            filme.setNota(Double.parseDouble(node.get("imdbRating").asText()));

            return repository.save(filme);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar filme: " + e.getMessage());
        }
    }

    public List<Filme> listarFilmes() {
        return repository.findAll();
    }
}
