package com.sistema.gestao.loja.bs.api;

/**
 * Exceção lançada quando algo dá errado na comunicação com a tech-store-api
 * (erro de rede, timeout, ou resposta de erro da API - 400/404/409/500 etc).
 */
public class ApiException extends Exception {

    private final int statusCode;

    public ApiException(String message) {
        super(message);
        this.statusCode = -1;
    }

    public ApiException(String message, int statusCode) {
        super(message);
        this.statusCode = statusCode;
    }

    public ApiException(String message, Throwable cause) {
        super(message, cause);
        this.statusCode = -1;
    }

    public int getStatusCode() {
        return statusCode;
    }
}
