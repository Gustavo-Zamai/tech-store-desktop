package com.sistema.gestao.loja.bs.reports.dto;

import java.math.BigDecimal;
import java.sql.Date;

/**
 * Espelha os campos de ReprintReport.jrxml
 * (id, idSale, Cliente, Vendedor, productName, price, quantity, total, saledAt).
 */
public class ReprintReportRow {

    private final Integer id;
    private final Integer idSale;
    private final String cliente;
    private final String vendedor;
    private final String productName;
    private final BigDecimal price;
    private final Integer quantity;
    private final BigDecimal total;
    private final Date saledAt;

    public ReprintReportRow(Integer id, Integer idSale, String cliente, String vendedor,
                             String productName, BigDecimal price, Integer quantity,
                             BigDecimal total, Date saledAt) {
        this.id = id;
        this.idSale = idSale;
        this.cliente = cliente;
        this.vendedor = vendedor;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.total = total;
        this.saledAt = saledAt;
    }

    public Integer getId() {
        return id;
    }

    public Integer getIdSale() {
        return idSale;
    }

    public String getCliente() {
        return cliente;
    }

    public String getVendedor() {
        return vendedor;
    }

    public String getProductName() {
        return productName;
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
