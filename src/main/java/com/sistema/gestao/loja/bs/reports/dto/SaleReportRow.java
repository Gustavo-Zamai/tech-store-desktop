package com.sistema.gestao.loja.bs.reports.dto;

import java.math.BigDecimal;
import java.sql.Date;

/**
 * Espelha os campos de SaleReport.jrxml
 * (id, Produto, price, quantity, total, saledAt) - um item por linha.
 */
public class SaleReportRow {

    private final Integer id;
    private final String produto;
    private final BigDecimal price;
    private final Integer quantity;
    private final BigDecimal total;
    private final Date saledAt;

    public SaleReportRow(Integer id, String produto, BigDecimal price, Integer quantity,
                          BigDecimal total, Date saledAt) {
        this.id = id;
        this.produto = produto;
        this.price = price;
        this.quantity = quantity;
        this.total = total;
        this.saledAt = saledAt;
    }

    public Integer getId() {
        return id;
    }

    public String getProduto() {
        return produto;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public Date getSaledAt() {
        return saledAt;
    }
}
