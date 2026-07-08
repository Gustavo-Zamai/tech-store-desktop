package com.sistema.gestao.loja.bs.api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Espelha com.techstore.api.dto.response.ProdutoResponse.
 */
public class ProdutoResponse {

    private Integer id;
    private String nome;
    private String descricao;
    private BigDecimal precoVenda;
    private BigDecimal precoCompra;
    private Integer quantidade;
    private Integer idFornecedor;
    private String nomeFornecedor;
    private Integer idCategoria;
    private String descricaoCategoria;
    private Integer quantidadeMinima;
    private LocalDateTime dataCadastro;
    private boolean ativo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(BigDecimal precoVenda) {
        this.precoVenda = precoVenda;
    }

    public BigDecimal getPrecoCompra() {
        return precoCompra;
    }

    public void setPrecoCompra(BigDecimal precoCompra) {
        this.precoCompra = precoCompra;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Integer getIdFornecedor() {
        return idFornecedor;
    }

    public void setIdFornecedor(Integer idFornecedor) {
        this.idFornecedor = idFornecedor;
    }

    public String getNomeFornecedor() {
        return nomeFornecedor;
    }

    public void setNomeFornecedor(String nomeFornecedor) {
        this.nomeFornecedor = nomeFornecedor;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getDescricaoCategoria() {
        return descricaoCategoria;
    }

    public void setDescricaoCategoria(String descricaoCategoria) {
        this.descricaoCategoria = descricaoCategoria;
    }

    public Integer getQuantidadeMinima() {
        return quantidadeMinima;
    }

    public void setQuantidadeMinima(Integer quantidadeMinima) {
        this.quantidadeMinima = quantidadeMinima;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    // ---------- Dados fiscais / NFe e NFC-e ----------
    private String ncm;
    private String cfop;
    private String cest;
    private String unidadeComercial;
    private String unidadeTributavel;
    private String gtinEan;
    private Integer origemMercadoria;
    private String cstCsosnIcms;
    private java.math.BigDecimal aliquotaIcms;
    private String cstPis;
    private java.math.BigDecimal aliquotaPis;
    private String cstCofins;
    private java.math.BigDecimal aliquotaCofins;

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

    public String getUnidadeComercial() {
        return unidadeComercial;
    }

    public void setUnidadeComercial(String unidadeComercial) {
        this.unidadeComercial = unidadeComercial;
    }

    public String getUnidadeTributavel() {
        return unidadeTributavel;
    }

    public void setUnidadeTributavel(String unidadeTributavel) {
        this.unidadeTributavel = unidadeTributavel;
    }

    public String getGtinEan() {
        return gtinEan;
    }

    public void setGtinEan(String gtinEan) {
        this.gtinEan = gtinEan;
    }

    public Integer getOrigemMercadoria() {
        return origemMercadoria;
    }

    public void setOrigemMercadoria(Integer origemMercadoria) {
        this.origemMercadoria = origemMercadoria;
    }

    public String getCstCsosnIcms() {
        return cstCsosnIcms;
    }

    public void setCstCsosnIcms(String cstCsosnIcms) {
        this.cstCsosnIcms = cstCsosnIcms;
    }

    public java.math.BigDecimal getAliquotaIcms() {
        return aliquotaIcms;
    }

    public void setAliquotaIcms(java.math.BigDecimal aliquotaIcms) {
        this.aliquotaIcms = aliquotaIcms;
    }

    public String getCstPis() {
        return cstPis;
    }

    public void setCstPis(String cstPis) {
        this.cstPis = cstPis;
    }

    public java.math.BigDecimal getAliquotaPis() {
        return aliquotaPis;
    }

    public void setAliquotaPis(java.math.BigDecimal aliquotaPis) {
        this.aliquotaPis = aliquotaPis;
    }

    public String getCstCofins() {
        return cstCofins;
    }

    public void setCstCofins(String cstCofins) {
        this.cstCofins = cstCofins;
    }

    public java.math.BigDecimal getAliquotaCofins() {
        return aliquotaCofins;
    }

    public void setAliquotaCofins(java.math.BigDecimal aliquotaCofins) {
        this.aliquotaCofins = aliquotaCofins;
    }

    /**
     * Converte este DTO de resposta da API para o Model Product usado nas telas Swing.
     * Fornecedor e Categoria vêm "achatados" (só nome/descrição) porque a API não
     * retorna os objetos completos, só id + nome. Para telas que precisam do objeto
     * completo de Supplier/Category (com CNPJ etc), é necessário buscar à parte.
     */
    public com.sistema.gestao.loja.bs.model.Product toProduct() {
        com.sistema.gestao.loja.bs.model.Product product = new com.sistema.gestao.loja.bs.model.Product();
        product.setId(this.id != null ? this.id : 0);
        product.setName(this.nome);
        product.setDescription(this.descricao);
        product.setPrice(this.precoVenda != null ? this.precoVenda.doubleValue() : 0);
        product.setPurchasePrice(this.precoCompra != null ? this.precoCompra.doubleValue() : 0);
        product.setAmount(this.quantidade != null ? this.quantidade : 0);
        product.setMinimumStock(this.quantidadeMinima != null ? this.quantidadeMinima : 0);
        product.setRegistrationDate(this.dataCadastro);
        product.setActive(this.ativo);

        product.setNcm(this.ncm);
        product.setCfop(this.cfop);
        product.setCest(this.cest);
        product.setCommercialUnit(this.unidadeComercial);
        product.setTaxableUnit(this.unidadeTributavel);
        product.setGtinEan(this.gtinEan);
        product.setOrigin(this.origemMercadoria);
        product.setIcmsCstCsosn(this.cstCsosnIcms);
        product.setIcmsRate(this.aliquotaIcms != null ? this.aliquotaIcms.doubleValue() : null);
        product.setPisCst(this.cstPis);
        product.setPisRate(this.aliquotaPis != null ? this.aliquotaPis.doubleValue() : null);
        product.setCofinsCst(this.cstCofins);
        product.setCofinsRate(this.aliquotaCofins != null ? this.aliquotaCofins.doubleValue() : null);

        com.sistema.gestao.loja.bs.model.Category category = new com.sistema.gestao.loja.bs.model.Category();
        category.setId(this.idCategoria != null ? this.idCategoria : 0);
        category.setDescription(this.descricaoCategoria);
        product.setCategory(category);

        com.sistema.gestao.loja.bs.model.Supplier supplier = new com.sistema.gestao.loja.bs.model.Supplier();
        supplier.setId(this.idFornecedor != null ? this.idFornecedor : 0);
        supplier.setFullname(this.nomeFornecedor);
        product.setSupplier(supplier);

        return product;
    }
}
