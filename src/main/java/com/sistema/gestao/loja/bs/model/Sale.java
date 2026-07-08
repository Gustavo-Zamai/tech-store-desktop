package com.sistema.gestao.loja.bs.model;

public class Sale {

    private int id;
    private Customer customer;
    private String employeeName;
    private String saledAt;
    private double total;
    private String paymentMethod;

    // ---------- Emissão fiscal (NFe/NFC-e) ----------
    private Integer fiscalDocumentType; // 55-NFe, 65-NFC-e
    private String accessKey; // chave de acesso (44 dígitos)
    private Integer issuedNumber;
    private Integer issuedSeries;
    private String authorizationProtocol;
    private String fiscalStatus; // PENDENTE, AUTORIZADA, REJEITADA, CANCELADA, NAO_EMITIDA
    private String rejectionReason;
    private Integer presenceIndicator;
    private String authorizationDate;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getSaledAt() {
        return saledAt;
    }

    public void setSaledAt(String saledAt) {
        this.saledAt = saledAt;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Integer getFiscalDocumentType() {
        return fiscalDocumentType;
    }

    public void setFiscalDocumentType(Integer fiscalDocumentType) {
        this.fiscalDocumentType = fiscalDocumentType;
    }

    public String getAccessKey() {
        return accessKey;
    }

    public void setAccessKey(String accessKey) {
        this.accessKey = accessKey;
    }

    public Integer getIssuedNumber() {
        return issuedNumber;
    }

    public void setIssuedNumber(Integer issuedNumber) {
        this.issuedNumber = issuedNumber;
    }

    public Integer getIssuedSeries() {
        return issuedSeries;
    }

    public void setIssuedSeries(Integer issuedSeries) {
        this.issuedSeries = issuedSeries;
    }

    public String getAuthorizationProtocol() {
        return authorizationProtocol;
    }

    public void setAuthorizationProtocol(String authorizationProtocol) {
        this.authorizationProtocol = authorizationProtocol;
    }

    public String getFiscalStatus() {
        return fiscalStatus;
    }

    public void setFiscalStatus(String fiscalStatus) {
        this.fiscalStatus = fiscalStatus;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public Integer getPresenceIndicator() {
        return presenceIndicator;
    }

    public void setPresenceIndicator(Integer presenceIndicator) {
        this.presenceIndicator = presenceIndicator;
    }

    public String getAuthorizationDate() {
        return authorizationDate;
    }

    public void setAuthorizationDate(String authorizationDate) {
        this.authorizationDate = authorizationDate;
    }
}
