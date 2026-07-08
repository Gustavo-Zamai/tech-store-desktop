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

    // ---------- Emissão fiscal (NFe/NFC-e) ----------
    private Integer documentoFiscalTipo;
    private String chaveAcesso;
    private Integer numeroNotaFiscal;
    private Integer serieNotaFiscal;
    private String protocoloAutorizacao;
    private String statusEmissaoFiscal;
    private String motivoRejeicao;
    private Integer indicadorPresenca;
    private LocalDateTime dataAutorizacao;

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

    public Integer getDocumentoFiscalTipo() {
        return documentoFiscalTipo;
    }

    public void setDocumentoFiscalTipo(Integer documentoFiscalTipo) {
        this.documentoFiscalTipo = documentoFiscalTipo;
    }

    public String getChaveAcesso() {
        return chaveAcesso;
    }

    public void setChaveAcesso(String chaveAcesso) {
        this.chaveAcesso = chaveAcesso;
    }

    public Integer getNumeroNotaFiscal() {
        return numeroNotaFiscal;
    }

    public void setNumeroNotaFiscal(Integer numeroNotaFiscal) {
        this.numeroNotaFiscal = numeroNotaFiscal;
    }

    public Integer getSerieNotaFiscal() {
        return serieNotaFiscal;
    }

    public void setSerieNotaFiscal(Integer serieNotaFiscal) {
        this.serieNotaFiscal = serieNotaFiscal;
    }

    public String getProtocoloAutorizacao() {
        return protocoloAutorizacao;
    }

    public void setProtocoloAutorizacao(String protocoloAutorizacao) {
        this.protocoloAutorizacao = protocoloAutorizacao;
    }

    public String getStatusEmissaoFiscal() {
        return statusEmissaoFiscal;
    }

    public void setStatusEmissaoFiscal(String statusEmissaoFiscal) {
        this.statusEmissaoFiscal = statusEmissaoFiscal;
    }

    public String getMotivoRejeicao() {
        return motivoRejeicao;
    }

    public void setMotivoRejeicao(String motivoRejeicao) {
        this.motivoRejeicao = motivoRejeicao;
    }

    public Integer getIndicadorPresenca() {
        return indicadorPresenca;
    }

    public void setIndicadorPresenca(Integer indicadorPresenca) {
        this.indicadorPresenca = indicadorPresenca;
    }

    public LocalDateTime getDataAutorizacao() {
        return dataAutorizacao;
    }

    public void setDataAutorizacao(LocalDateTime dataAutorizacao) {
        this.dataAutorizacao = dataAutorizacao;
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
        sale.setEmployeeName(this.nomeFuncionario);

        sale.setFiscalDocumentType(this.documentoFiscalTipo);
        sale.setAccessKey(this.chaveAcesso);
        sale.setIssuedNumber(this.numeroNotaFiscal);
        sale.setIssuedSeries(this.serieNotaFiscal);
        sale.setAuthorizationProtocol(this.protocoloAutorizacao);
        sale.setFiscalStatus(this.statusEmissaoFiscal);
        sale.setRejectionReason(this.motivoRejeicao);
        sale.setPresenceIndicator(this.indicadorPresenca);
        if (this.dataAutorizacao != null) {
            sale.setAuthorizationDate(this.dataAutorizacao.format(
                    java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
        }

        Customer customer = new Customer();
        customer.setId(this.idCliente != null ? this.idCliente : 0);
        customer.setFullname(this.nomeCliente);
        sale.setCustomer(customer);

        return sale;
    }
}
