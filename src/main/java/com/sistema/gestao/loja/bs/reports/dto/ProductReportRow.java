package com.sistema.gestao.loja.bs.reports.dto;

import java.math.BigDecimal;

/**
 * Espelha os campos de ProductReport.jrxml
 * (id, productName, price, amount, fullname, categoryDescription).
 * "fullname" aqui é o nome do fornecedor (era assim na query SQL antiga).
 */
public class ProductReportRow {

    private final Integer id;
    private final String productName;
    private final BigDecimal price;
    private final Integer amount;
    private final String fullname;
    private final String categoryDescription;

    public ProductReportRow(Integer id, String productName, BigDecimal price, Integer amount,
                             String fullname, String categoryDescription) {
        this.id = id;
        this.productName = productName;
        this.price = price;
        this.amount = amount;
        this.fullname = fullname;
        this.categoryDescription = categoryDescription;
    }

    public Integer getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getAmount() {
        return amount;
    }

    public String getFullname() {
        return fullname;
    }

    public String getCategoryDescription() {
        return categoryDescription;
    }
}
