package com.sistema.gestao.loja.bs.api.dto;

import com.sistema.gestao.loja.bs.model.Category;

import java.time.LocalDateTime;

/**
 * Espelha com.techstore.api.dto.response.CategoriaResponse.
 */
public class CategoriaResponse {

    private Integer id;
    private String descricao;
    private LocalDateTime dataCadastro;
    private boolean ativo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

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

    public Category toCategory() {
        Category category = new Category();
        category.setId(this.id != null ? this.id : 0);
        category.setDescription(this.descricao);
        category.setRegistrationDate(this.dataCadastro);
        category.setActive(this.ativo);
        return category;
    }
}
