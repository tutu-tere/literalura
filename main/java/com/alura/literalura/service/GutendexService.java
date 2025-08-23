// src/main/java/com/alura/literalura/service/GutendexService.java
package com.alura.literalura.service;

import com.alura.literalura.dto.DatosLibro;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class GutendexService {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private static final String URL_BASE = "https://gutendex.com/books/";

    public DatosLibro buscarLibroPorTitulo(String titulo) {
        // Usamos URI.create() para manejar correctamente los espacios (%20)
        String url = URL_BASE + "?search=" + titulo.replace(" ","+");
        URI uri = URI.create(url);

        try {
            System.out.println("🔍 Buscando en: " + uri); // Para depurar

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Accept", "application/json")
                    .build();

            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                String json = response.body();
                var rootNode = objectMapper.readTree(json);
                var resultados = rootNode.get("results");

                if (resultados.size() > 0) {
                    return objectMapper.treeToValue(resultados.get(0), DatosLibro.class);
                } else {
                    throw new RuntimeException("❌ No se encontró ningún libro con el título: '" + titulo + "'");
                }
            } else {
                throw new RuntimeException("❌ Error en la API: código HTTP " + response.statusCode());
            }

        } catch (Exception e) {
            System.err.println("💥 Error al consumir la API:");
            e.printStackTrace();
            throw new RuntimeException("Error de red o formato JSON: " + e.getMessage(), e);
        }
    }
}