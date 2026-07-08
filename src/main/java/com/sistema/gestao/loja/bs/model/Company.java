package com.sistema.gestao.loja.bs.model;

import java.time.LocalDateTime;

public class Company {

    private int id;
    private String name; // razão social
    private String tradeName; // nome fantasia
    private String cnpj;
    private String email;
    private String phone;
    private String cep;
    private String address;
    private int houseNumber;
    private String hood;
    private String city;
    private String state;
    private String logoUrl;
    private LocalDateTime registrationDate;
    private boolean active = true;

    // ---------- Dados fiscais / NFe e NFC-e ----------
    private String stateRegistration; // Inscrição Estadual
    private String municipalRegistration; // Inscrição Municipal
    private Integer taxRegime; // CRT: 1-Simples Nacional, 2-Simples Nacional excesso sublimite, 3-Regime Normal
    private String cnae; // CNAE Fiscal
    private String ibgeCityCode;
    private String ibgeStateCode;
    private Integer nfeEnvironment; // tpAmb: 1-Produção, 2-Homologação (vale para NFe e NFC-e)
    private Integer nfeSeries;
    private Integer nextNfeNumber;
    private Integer nfceSeries;
    private Integer nextNfceNumber;
    private String certificatePath;
    private String certificatePassword;
    private LocalDateTime certificateExpiration;
    private String cscId; // exclusivo NFC-e
    private String cscToken; // exclusivo NFC-e

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTradeName() {
        return tradeName;
    }

    public void setTradeName(String tradeName) {
        this.tradeName = tradeName;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getHouseNumber() {
        return houseNumber;
    }

    public void setHouseNumber(int houseNumber) {
        this.houseNumber = houseNumber;
    }

    public String getHood() {
        return hood;
    }

    public void setHood(String hood) {
        this.hood = hood;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getStateRegistration() {
        return stateRegistration;
    }

    public void setStateRegistration(String stateRegistration) {
        this.stateRegistration = stateRegistration;
    }

    public String getMunicipalRegistration() {
        return municipalRegistration;
    }

    public void setMunicipalRegistration(String municipalRegistration) {
        this.municipalRegistration = municipalRegistration;
    }

    public Integer getTaxRegime() {
        return taxRegime;
    }

    public void setTaxRegime(Integer taxRegime) {
        this.taxRegime = taxRegime;
    }

    public String getCnae() {
        return cnae;
    }

    public void setCnae(String cnae) {
        this.cnae = cnae;
    }

    public String getIbgeCityCode() {
        return ibgeCityCode;
    }

    public void setIbgeCityCode(String ibgeCityCode) {
        this.ibgeCityCode = ibgeCityCode;
    }

    public String getIbgeStateCode() {
        return ibgeStateCode;
    }

    public void setIbgeStateCode(String ibgeStateCode) {
        this.ibgeStateCode = ibgeStateCode;
    }

    public Integer getNfeEnvironment() {
        return nfeEnvironment;
    }

    public void setNfeEnvironment(Integer nfeEnvironment) {
        this.nfeEnvironment = nfeEnvironment;
    }

    public Integer getNfeSeries() {
        return nfeSeries;
    }

    public void setNfeSeries(Integer nfeSeries) {
        this.nfeSeries = nfeSeries;
    }

    public Integer getNextNfeNumber() {
        return nextNfeNumber;
    }

    public void setNextNfeNumber(Integer nextNfeNumber) {
        this.nextNfeNumber = nextNfeNumber;
    }

    public Integer getNfceSeries() {
        return nfceSeries;
    }

    public void setNfceSeries(Integer nfceSeries) {
        this.nfceSeries = nfceSeries;
    }

    public Integer getNextNfceNumber() {
        return nextNfceNumber;
    }

    public void setNextNfceNumber(Integer nextNfceNumber) {
        this.nextNfceNumber = nextNfceNumber;
    }

    public String getCertificatePath() {
        return certificatePath;
    }

    public void setCertificatePath(String certificatePath) {
        this.certificatePath = certificatePath;
    }

    public String getCertificatePassword() {
        return certificatePassword;
    }

    public void setCertificatePassword(String certificatePassword) {
        this.certificatePassword = certificatePassword;
    }

    public LocalDateTime getCertificateExpiration() {
        return certificateExpiration;
    }

    public void setCertificateExpiration(LocalDateTime certificateExpiration) {
        this.certificateExpiration = certificateExpiration;
    }

    public String getCscId() {
        return cscId;
    }

    public void setCscId(String cscId) {
        this.cscId = cscId;
    }

    public String getCscToken() {
        return cscToken;
    }

    public void setCscToken(String cscToken) {
        this.cscToken = cscToken;
    }

    @Override
    public String toString() {
        return this.name;
    }
}
