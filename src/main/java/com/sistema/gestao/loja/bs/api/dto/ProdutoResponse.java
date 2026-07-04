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
