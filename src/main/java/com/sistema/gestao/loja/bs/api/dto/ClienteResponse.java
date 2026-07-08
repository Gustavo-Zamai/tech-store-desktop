/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistema.gestao.loja.bs.api.dto;

import com.sistema.gestao.loja.bs.model.Customer;
import java.time.LocalDateTime;

/**
 *
 * @author gusta
 */
public class ClienteResponse {
    private Integer id;
    private String nomeCompleto;
    private String cpf;
    private String email;
    private String telefone;
    private String cep;
    private String endereco;
    private Integer numero;
    private String bairro;
    private String cidade;
    private String estado;
    private LocalDateTime dataCadastro;
    private boolean ativo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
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

    private Integer indicadorIe;

    public Integer getIndicadorIe() {
        return indicadorIe;
    }

    public void setIndicadorIe(Integer indicadorIe) {
        this.indicadorIe = indicadorIe;
    }

    /**
     * Converte este DTO de resposta da API para o Model Customer usado nas telas Swing.
     */
    public Customer toCustomer() {
        Customer customer = new Customer();
        customer.setId(this.id != null ? this.id : 0);
        customer.setFullname(this.nomeCompleto);
        customer.setCpf(this.cpf);
        customer.setEmail(this.email);
        customer.setPhone(this.telefone);
        customer.setCep(this.cep);
        customer.setAddress(this.endereco);
        customer.setHouseNumber(this.numero != null ? this.numero : 0);
        customer.setHood(this.bairro);
        customer.setCity(this.cidade);
        customer.setState(this.estado);
        customer.setIndicatorIe(this.indicadorIe);
        return customer;
    }

}
