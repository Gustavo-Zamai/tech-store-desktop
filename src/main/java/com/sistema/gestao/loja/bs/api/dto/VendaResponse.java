/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistema.gestao.loja.bs.api.dto;

import com.sistema.gestao.loja.bs.model.Customer;
import com.sistema.gestao.loja.bs.model.Sale;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author gusta
 */
public class VendaResponse {
    private Integer id;
    private Integer idCliente;
    private String nomeCliente;
    private Integer idFuncionario;
    private String nomeFuncionario;
    private LocalDateTime dataVenda;
    private String metodoPagamento;
    private BigDecimal total;
    private BigDecimal desconto;
    private BigDecimal subtotal;
    private String observacao;
    private String status;
    private List<ItemVendaResponse> itens;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public Integer getIdFuncionario() {
        return idFuncionario;
    }

    public void setIdFuncionario(Integer idFuncionario) {
        this.idFuncionario = idFuncionario;
    }

    public String getNomeFuncionario() {
        return nomeFuncionario;
    }

    public void setNomeFuncionario(String nomeFuncionario) {
        this.nomeFuncionario = nomeFuncionario;
    }

    public LocalDateTime getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDateTime dataVenda) {
        this.dataVenda = dataVenda;
    }

    public String getMetodoPagamento() {
        return metodoPagamento;
    }

    public void setMetodoPagamento(String metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getDesconto() {
        return desconto;
    }

    public void setDesconto(BigDecimal desconto) {
        this.desconto = desconto;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<ItemVendaResponse> getItens() {
        return itens;
    }

    public void setItens(List<ItemVendaResponse> itens) {
        this.itens = itens;
    }

    /**
     * Converte este DTO de resposta da API para o Model Sale usado nas telas Swing.
     */
    public Sale toSale() {
        Sale sale = new Sale();
        sale.setId(this.id != null ? this.id : 0);
        
        if (this.dataVenda != null) {
            // Formata a data para o padrão usado nas telas
            java.time.format.DateTimeFormatter formatter = 
                java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
            sale.setSaledAt(this.dataVenda.format(formatter));
        }
        
        sale.setTotal(this.total != null ? this.total.doubleValue() : 0);
        sale.setPaymentMethod(this.metodoPagamento);

        Customer customer = new Customer();
        customer.setId(this.idCliente != null ? this.idCliente : 0);
        customer.setFullname(this.nomeCliente);
        sale.setCustomer(customer);

        return sale;
    }
}
