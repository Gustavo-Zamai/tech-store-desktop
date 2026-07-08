package com.sistema.gestao.loja.bs.api.service;

import com.sistema.gestao.loja.bs.api.ApiClient;
import com.sistema.gestao.loja.bs.api.ApiException;
import com.sistema.gestao.loja.bs.api.dto.EmpresaRequest;
import com.sistema.gestao.loja.bs.api.dto.EmpresaResponse;
import com.sistema.gestao.loja.bs.model.Company;

import javax.swing.JOptionPane;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * CRUD de empresas. A API (/api/empresas) não tem endpoint de busca por
 * nome, então GetCompany/FilterCompany buscam todas e filtram aqui mesmo,
 * igual ao CategoriaApiService.
 */
public class EmpresaApiService {

    private static final String PATH = "/api/empresas";

    public Company SaveCompany(Company company) {
        try {
            EmpresaResponse response = ApiClient.post(PATH, toRequest(company), EmpresaResponse.class);
            JOptionPane.showMessageDialog(null, "Empresa adicionada com sucesso!");
            return response.toCompany();
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar a empresa: " + e.getMessage());
            return null;
        }
    }

    public Company GetCompanyById(int id) {
        try {
            EmpresaResponse response = ApiClient.get(PATH + "/" + id, EmpresaResponse.class);
            return response.toCompany();
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar a empresa informada: " + e.getMessage());
            return null;
        }
    }

    // Devolve uma Company "vazia" (não null) se não achar, para o chamador
    // checar getName() != null sem tomar NullPointerException.
    public Company GetCompany(String name) {
        List<Company> todas = ListCompany();
        if (todas == null) {
            return new Company();
        }
        String alvo = stripWildcards(name).trim();
        for (Company c : todas) {
            if (c.getName() != null && c.getName().equalsIgnoreCase(alvo)) {
                return c;
            }
        }
        return new Company();
    }

    public List<Company> ListCompany() {
        try {
            EmpresaResponse[] arr = ApiClient.get(PATH, EmpresaResponse[].class);
            return toCompanyList(arr);
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar as empresas: " + e.getMessage());
            return null;
        }
    }

    public List<Company> FilterCompany(String pattern) {
        List<Company> todas = ListCompany();
        if (todas == null) {
            return null;
        }
        String alvo = stripWildcards(pattern).trim().toLowerCase();
        List<Company> filtradas = new ArrayList<>();
        for (Company c : todas) {
            if (c.getName() != null && c.getName().toLowerCase().contains(alvo)) {
                filtradas.add(c);
            }
        }
        return filtradas;
    }

    public Company EditCompany(Company company) {
        try {
            EmpresaResponse response = ApiClient.put(PATH + "/" + company.getId(), toRequest(company), EmpresaResponse.class);
            JOptionPane.showMessageDialog(null, "Alteração realizada com sucesso!");
            return response.toCompany();
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar dados da empresa: " + e.getMessage());
            return null;
        }
    }

    public void DeleteCompany(Company company) {
        try {
            ApiClient.delete(PATH + "/" + company.getId());
            JOptionPane.showMessageDialog(null, "Empresa deletada com sucesso!");
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao deletar a empresa: " + e.getMessage());
        }
    }

    // ---------- helpers ----------

    private String stripWildcards(String value) {
        return value == null ? "" : value.replace("%", "");
    }

    private List<Company> toCompanyList(EmpresaResponse[] arr) {
        List<Company> list = new ArrayList<>();
        if (arr != null) {
            for (EmpresaResponse r : arr) {
                list.add(r.toCompany());
            }
        }
        return list;
    }

    private EmpresaRequest toRequest(Company c) {
        EmpresaRequest r = new EmpresaRequest();
        r.setNome(c.getName());
        r.setNomeFantasia(c.getTradeName());
        r.setCnpj(c.getCnpj());
        r.setEmail(c.getEmail());
        r.setTelefone(c.getPhone());
        r.setCep(c.getCep());
        r.setEndereco(c.getAddress());
        r.setNumero(c.getHouseNumber());
        r.setBairro(c.getHood());
        r.setCidade(c.getCity());
        r.setEstado(c.getState());
        r.setLogoUrl(c.getLogoUrl());
        r.setAtivo(c.isActive());
        r.setInscricaoEstadual(c.getStateRegistration());
        r.setInscricaoMunicipal(c.getMunicipalRegistration());
        r.setRegimeTributario(c.getTaxRegime());
        r.setCnaeFiscal(c.getCnae());
        r.setCodigoMunicipioIbge(c.getIbgeCityCode());
        r.setCodigoUfIbge(c.getIbgeStateCode());
        r.setAmbienteNfe(c.getNfeEnvironment());
        r.setSerieNfe(c.getNfeSeries());
        r.setProximoNumeroNfe(c.getNextNfeNumber());
        r.setSerieNfce(c.getNfceSeries());
        r.setProximoNumeroNfce(c.getNextNfceNumber());
        r.setCertificadoCaminho(c.getCertificatePath());
        r.setCertificadoSenha(c.getCertificatePassword());
        r.setCertificadoValidade(c.getCertificateExpiration());
        r.setCscId(c.getCscId());
        r.setCscToken(c.getCscToken());
        return r;
    }
}
