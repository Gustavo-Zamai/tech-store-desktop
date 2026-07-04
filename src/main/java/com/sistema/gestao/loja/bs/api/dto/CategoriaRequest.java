package com.sistema.gestao.loja.bs.api.dto;

import java.time.LocalDateTime;

/**
 * Espelha com.techstore.api.dto.request.CategoriaRequest.
 */
public class CategoriaRequest {

    private String descricao;
    private LocalDateTime dataCadastro;
    private boolean ativo;

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
