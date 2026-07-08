package com.sistema.gestao.loja.bs.reports.dto;

/**
 * Espelha os campos declarados em CategoryReport.jrxml (id, categoryDescription).
 * O nome dos getters precisa bater exatamente com o nome dos campos do relatório.
 */
public class CategoryReportRow {

    private final Integer id;
    private final String categoryDescription;

    public CategoryReportRow(Integer id, String categoryDescription) {
        this.id = id;
        this.categoryDescription = categoryDescription;
    }

    public Integer getId() {
        return id;
    }

    public String getCategoryDescription() {
        return categoryDescription;
    }
}
