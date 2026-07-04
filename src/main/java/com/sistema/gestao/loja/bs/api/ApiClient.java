package com.sistema.gestao.loja.bs.api;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;

/**
 * Classe central de comunicação com a tech-store-api.
 * Substitui o acesso direto via JDBC (Connections/DAO) por chamadas HTTP REST.
 */
public class ApiClient {

    // Ajuste aqui caso a API rode em outro host/porta
    private static final String BASE_URL = "http://localhost:8080";

    private static final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    private static final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    public static ObjectMapper getMapper() {
        return mapper;
    }

    public static <T> T get(String path, Class<T> responseType) throws ApiException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();
        return execute(request, responseType);
    }

    public static <T> T post(String path, Object body, Class<T> responseType) throws ApiException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .timeout(Duration.ofSeconds(10))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(writeJson(body)))
                .build();
        return execute(request, responseType);
    }

    public static <T> T put(String path, Object body, Class<T> responseType) throws ApiException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .timeout(Duration.ofSeconds(10))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(writeJson(body)))
                .build();
        return execute(request, responseType);
    }

    public static void delete(String path) throws ApiException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .timeout(Duration.ofSeconds(10))
                .DELETE()
                .build();
        execute(request, Void.class);
    }

    // ---------- internos ----------

    private static String writeJson(Object body) throws ApiException {
        try {
            return mapper.writeValueAsString(body);
        } catch (Exception e) {
            throw new ApiException("Erro ao converter objeto para JSON: " + e.getMessage(), e);
        }
    }

    private static <T> T execute(HttpRequest request, Class<T> responseType) throws ApiException {
        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            int status = response.statusCode();
            String responseBody = response.body();

            if (status >= 200 && status < 300) {
                if (responseType == Void.class || responseBody == null || responseBody.isBlank()) {
                    return null;
                }
                return mapper.readValue(responseBody, responseType);
            }

            // Tenta extrair uma mensagem de erro amigável do corpo (padrão GlobalExceptionHandler da API)
            String message = extractErrorMessage(responseBody, status);
            throw new ApiException(message, status);

        } catch (HttpTimeoutException e) {
            throw new ApiException("A API não respondeu a tempo. Verifique se ela está rodando em " + BASE_URL, e);
        } catch (IOException e) {
            throw new ApiException("Não foi possível conectar à API em " + BASE_URL + ". Ela está rodando?", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ApiException("Requisição interrompida: " + e.getMessage(), e);
        }
    }

    private static String extractErrorMessage(String body, int status) {
        try {
            var node = mapper.readTree(body);
            if (node.has("message")) {
                return node.get("message").asText();
            }
        } catch (Exception ignored) {
            // corpo não é JSON ou não tem "message"; cai no fallback abaixo
        }
        return "Erro na comunicação com a API (HTTP " + status + ")";
    }
}
