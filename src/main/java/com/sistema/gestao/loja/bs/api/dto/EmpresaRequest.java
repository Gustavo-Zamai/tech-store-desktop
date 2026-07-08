package com.sistema.gestao.loja.bs.api.dto;

import java.time.LocalDateTime;

/**
 * Espelha com.techstore.api.dto.request.EmpresaRequest (incluindo os campos
 * fiscais novos - se a API ainda não tiver sido atualizada com eles, ela
 * simplesmente ignora as propriedades desconhecidas no JSON).
 */
public class EmpresaRequest {

    private String nome;
    private String cnpj;
    private String email;
    private String telefone;
    private String cep;
    private String endereco;
    private Integer numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String logoUrl;
    private Boolean ativo;

    private String nomeFantasia;
    private String inscricaoEstadual;
    private String inscricaoMunicipal;
    private Integer regimeTributario;
    private String cnaeFiscal;
    private String codigoMunicipioIbge;
    private String codigoUfIbge;
    private Integer ambienteNfe;
    private Integer serieNfe;
    private Integer proximoNumeroNfe;
    private Integer serieNfce;
    private Integer proximoNumeroNfce;
    private String certificadoCaminho;
    private String certificadoSenha;
    private LocalDateTime certificadoValidade;
    private String cscId;
    private String cscToken;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }

    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    public String getInscricaoEstadual() {
        return inscricaoEstadual;
    }

    public void setInscricaoEstadual(String inscricaoEstadual) {
        this.inscricaoEstadual = inscricaoEstadual;
    }

    public String getInscricaoMunicipal() {
        return inscricaoMunicipal;
    }

    public void setInscricaoMunicipal(String inscricaoMunicipal) {
        this.inscricaoMunicipal = inscricaoMunicipal;
    }

    public Integer getRegimeTributario() {
        return regimeTributario;
    }

    public void setRegimeTributario(Integer regimeTributario) {
        this.regimeTributario = regimeTributario;
    }

    public String getCnaeFiscal() {
        return cnaeFiscal;
    }

    public void setCnaeFiscal(String cnaeFiscal) {
        this.cnaeFiscal = cnaeFiscal;
    }

    public String getCodigoMunicipioIbge() {
        return codigoMunicipioIbge;
    }

    public void setCodigoMunicipioIbge(String codigoMunicipioIbge) {
        this.codigoMunicipioIbge = codigoMunicipioIbge;
    }

    public String getCodigoUfIbge() {
        return codigoUfIbge;
    }

    public void setCodigoUfIbge(String codigoUfIbge) {
        this.codigoUfIbge = codigoUfIbge;
    }

    public Integer getAmbienteNfe() {
        return ambienteNfe;
    }

    public void setAmbienteNfe(Integer ambienteNfe) {
        this.ambienteNfe = ambienteNfe;
    }

    public Integer getSerieNfe() {
        return serieNfe;
    }

    public void setSerieNfe(Integer serieNfe) {
        this.serieNfe = serieNfe;
    }

    public Integer getProximoNumeroNfe() {
        return proximoNumeroNfe;
    }

    public void setProximoNumeroNfe(Integer proximoNumeroNfe) {
        this.proximoNumeroNfe = proximoNumeroNfe;
    }

    public Integer getSerieNfce() {
        return serieNfce;
    }

    public void setSerieNfce(Integer serieNfce) {
        this.serieNfce = serieNfce;
    }

    public Integer getProximoNumeroNfce() {
        return proximoNumeroNfce;
    }

    public void setProximoNumeroNfce(Integer proximoNumeroNfce) {
        this.proximoNumeroNfce = proximoNumeroNfce;
    }

    public String getCertificadoCaminho() {
        return certificadoCaminho;
    }

    public void setCertificadoCaminho(String certificadoCaminho) {
        this.certificadoCaminho = certificadoCaminho;
    }

    public String getCertificadoSenha() {
        return certificadoSenha;
    }

    public void setCertificadoSenha(String certificadoSenha) {
        this.certificadoSenha = certificadoSenha;
    }

    public LocalDateTime getCertificadoValidade() {
        return certificadoValidade;
    }

    public void setCertificadoValidade(LocalDateTime certificadoValidade) {
        this.certificadoValidade = certificadoValidade;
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
}
