package com.sistema.gestao.loja.bs.reports.dto;

/**
 * Espelha os campos de SupplierReport.jrxml (id, fullname, email, Endereço).
 */
public class SupplierReportRow {

    private final Integer id;
    private final String fullname;
    private final String email;
    private final String endereco;

    public SupplierReportRow(Integer id, String fullname, String email, String endereco) {
        this.id = id;
        this.fullname = fullname;
        this.email = email;
        this.endereco = endereco;
    }

    public Integer getId() {
        return id;
    }

    public String getFullname() {
        return fullname;
    }

    public String getEmail() {
        return email;
    }

    public String getEndereço() {
        return endereco;
    }
}
