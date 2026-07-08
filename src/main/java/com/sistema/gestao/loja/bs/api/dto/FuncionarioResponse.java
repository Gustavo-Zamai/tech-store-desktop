/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistema.gestao.loja.bs.api.dto;

import com.sistema.gestao.loja.bs.model.Employee;
import java.time.LocalDateTime;

/**
 *
 * @author gusta
 */
public class FuncionarioResponse {
 private Integer id;
    private String nomeCompleto;
    private String cpf;
    private String email;
    private String cargo;
    private String nivelAcesso;
    private String telefone;
    private String cep;
    private String endereco;
    private Integer numero;
    private String bairro;
    private String cidade;
    private String estado;
    private Integer idEmpresa;
    private String nomeEmpresa;
    private String imagemUrl;
    private LocalDateTime dataContratacao;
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

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getNivelAcesso() {
        return nivelAcesso;
    }

    public void setNivelAcesso(String nivelAcesso) {
        this.nivelAcesso = nivelAcesso;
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

    public Integer getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(Integer idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    public String getNomeEmpresa() {
        return nomeEmpresa;
    }

    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }

    public String getImagemUrl() {
        return imagemUrl;
    }

    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }

    public LocalDateTime getDataContratacao() {
        return dataContratacao;
    }

    public void setDataContratacao(LocalDateTime dataContratacao) {
        this.dataContratacao = dataContratacao;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    /**
     * Converte este DTO de resposta da API para o Model Employee usado nas telas Swing.
     */
    public Employee toEmployee() {
        Employee employee = new Employee();
        employee.setId(this.id != null ? this.id : 0);
        employee.setFullname(this.nomeCompleto);
        employee.setCpf(this.cpf);
        employee.setEmail(this.email);
        employee.setPasswd(null); // Senha não é retornada pela API por segurança
        employee.setPosition(this.cargo);
        employee.setAccessLevel(this.nivelAcesso);
        employee.setPhone(this.telefone);
        employee.setCep(this.cep);
        employee.setAddress(this.endereco);
        employee.setHouseNumber(this.numero != null ? this.numero : 0);
        employee.setHood(this.bairro);
        employee.setCity(this.cidade);
        employee.setState(this.estado);

        if (this.idEmpresa != null) {
            com.sistema.gestao.loja.bs.model.Company company = new com.sistema.gestao.loja.bs.model.Company();
            company.setId(this.idEmpresa);
            company.setName(this.nomeEmpresa);
            employee.setCompany(company);
        }

        return employee;
    }   
}
