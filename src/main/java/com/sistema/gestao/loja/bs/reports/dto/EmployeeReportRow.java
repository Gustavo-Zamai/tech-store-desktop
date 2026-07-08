package com.sistema.gestao.loja.bs.reports.dto;

/**
 * Espelha os campos de EmployeeReport.jrxml (id, fullname, position, Endereço).
 * "Endereço" é o mesmo texto concatenado que a query SQL antiga montava:
 * endereço, número, bairro, cidade-estado.
 */
public class EmployeeReportRow {

    private final Integer id;
    private final String fullname;
    private final String position;
    private final String endereco;

    public EmployeeReportRow(Integer id, String fullname, String position, String endereco) {
        this.id = id;
        this.fullname = fullname;
        this.position = position;
        this.endereco = endereco;
    }

    public Integer getId() {
        return id;
    }

    public String getFullname() {
        return fullname;
    }

    public String getPosition() {
        return position;
    }

    // Nome do getter tem que ser EXATAMENTE esse (com o "ç"), pois é assim que
    // o campo "Endereço" foi declarado no .jrxml.
    public String getEndereço() {
        return endereco;
    }
}
