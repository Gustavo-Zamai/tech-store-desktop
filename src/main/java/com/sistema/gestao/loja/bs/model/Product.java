package com.sistema.gestao.loja.bs.model;


import java.time.LocalDateTime;

public class Product {

    private int id;
    private String name;
    private String description;
    private double price; // preço de venda (precoVenda na API)
    private double purchasePrice; // precoCompra na API
    private int amount;
    private Supplier supplier;
    private Category category;
    private int minimumStock; // quantidadeMinima na API
    private LocalDateTime registrationDate; // dataCadastro na API
    private boolean active = true; // ativo na API

    // ---------- Dados fiscais / NFe e NFC-e ----------
    private String ncm;
    private String cfop;
    private String cest;
    private String commercialUnit;
    private String taxableUnit;
    private String gtinEan;
    private Integer origin; // origem da mercadoria (0-8)
    private String icmsCstCsosn;
    private Double icmsRate;
    private String pisCst;
    private Double pisRate;
    private String cofinsCst;
    private Double cofinsRate;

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public int getMinimumStock() {
        return minimumStock;
    }

    public void setMinimumStock(int minimumStock) {
        this.minimumStock = minimumStock;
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

    public String getNcm() {
        return ncm;
    }

    public void setNcm(String ncm) {
        this.ncm = ncm;
    }

    public String getCfop() {
        return cfop;
    }

    public void setCfop(String cfop) {
        this.cfop = cfop;
    }

    public String getCest() {
        return cest;
    }

    public void setCest(String cest) {
        this.cest = cest;
    }

    public String getCommercialUnit() {
        return commercialUnit;
    }

    public void setCommercialUnit(String commercialUnit) {
        this.commercialUnit = commercialUnit;
    }

    public String getTaxableUnit() {
        return taxableUnit;
    }

    public void setTaxableUnit(String taxableUnit) {
        this.taxableUnit = taxableUnit;
    }

    public String getGtinEan() {
        return gtinEan;
    }

    public void setGtinEan(String gtinEan) {
        this.gtinEan = gtinEan;
    }

    public Integer getOrigin() {
        return origin;
    }

    public void setOrigin(Integer origin) {
        this.origin = origin;
    }

    public String getIcmsCstCsosn() {
        return icmsCstCsosn;
    }

    public void setIcmsCstCsosn(String icmsCstCsosn) {
        this.icmsCstCsosn = icmsCstCsosn;
    }

    public Double getIcmsRate() {
        return icmsRate;
    }

    public void setIcmsRate(Double icmsRate) {
        this.icmsRate = icmsRate;
    }

    public String getPisCst() {
        return pisCst;
    }

    public void setPisCst(String pisCst) {
        this.pisCst = pisCst;
    }

    public Double getPisRate() {
        return pisRate;
    }

    public void setPisRate(Double pisRate) {
        this.pisRate = pisRate;
    }

    public String getCofinsCst() {
        return cofinsCst;
    }

    public void setCofinsCst(String cofinsCst) {
        this.cofinsCst = cofinsCst;
    }

    public Double getCofinsRate() {
        return cofinsRate;
    }

    public void setCofinsRate(Double cofinsRate) {
        this.cofinsRate = cofinsRate;
    }

}
