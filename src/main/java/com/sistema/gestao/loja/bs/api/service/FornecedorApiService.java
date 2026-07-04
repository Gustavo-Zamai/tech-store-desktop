/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistema.gestao.loja.bs.api.service;

import com.sistema.gestao.loja.bs.api.ApiClient;
import com.sistema.gestao.loja.bs.api.ApiException;
import com.sistema.gestao.loja.bs.api.dto.FornecedorRequest;
import com.sistema.gestao.loja.bs.api.dto.FornecedorResponse;
import com.sistema.gestao.loja.bs.model.Supplier;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author gusta
 */
public class FornecedorApiService {
  private static final String PATH = "/api/fornecedores";

    // ---------- criar ----------
    public Supplier SaveSupplier(Supplier supplier) {
        try {
            FornecedorRequest request = toRequest(supplier);
            FornecedorResponse response = ApiClient.post(PATH, request, FornecedorResponse.class);
            JOptionPane.showMessageDialog(null, "Fornecedor cadastrado com sucesso!");
            return response.toSupplier();
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar o fornecedor: " + e.getMessage());
            return null;
        }
    }

    // ---------- buscar por nome ----------
    // Mantém o mesmo comportamento do DAO antigo: se não achar, devolve um
    // Supplier "vazio" (não null), para o chamador checar getFullname() != null
    // sem tomar NullPointerException.
    public Supplier GetSupplier(String fullname) {
        try {
            FornecedorResponse[] arr = ApiClient.get(PATH, FornecedorResponse[].class);
            if (arr != null) {
                for (FornecedorResponse r : arr) {
                    if (fullname.equals(r.getNomeCompleto())) {
                        return r.toSupplier();
                    }
                }
            }
            return new Supplier();
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar o fornecedor informado: " + e.getMessage());
            return null;
        }
    }

    // ---------- listar todos ----------
    public List<Supplier> ListSupplier() {
        try {
            FornecedorResponse[] arr = ApiClient.get(PATH, FornecedorResponse[].class);
            return toSupplierList(arr);
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar os fornecedores: " + e.getMessage());
            return null;
        }
    }

    // ---------- filtrar por nome ----------
    public List<Supplier> FilterSupplier(String fullname) {
        try {
            FornecedorResponse[] arr = ApiClient.get(PATH, FornecedorResponse[].class);
            List<Supplier> list = new ArrayList<>();
            if (arr != null) {
                String search = fullname.toLowerCase().replace("%", "");
                for (FornecedorResponse r : arr) {
                    if (r.getNomeCompleto().toLowerCase().contains(search)) {
                        list.add(r.toSupplier());
                    }
                }
            }
            return list;
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar os fornecedores: " + e.getMessage());
            return null;
        }
    }

    // ---------- editar ----------
    public void EditSupplier(Supplier supplier) {
        try {
            FornecedorRequest request = toRequest(supplier);
            ApiClient.put(PATH + "/" + supplier.getId(), request, FornecedorResponse.class);
            JOptionPane.showMessageDialog(null, "Alteração realizada com sucesso!");
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar dados do fornecedor: " + e.getMessage());
        }
    }

    // ---------- deletar ----------
    public void DeleteSupplier(Supplier supplier) {
        try {
            ApiClient.delete(PATH + "/" + supplier.getId());
            JOptionPane.showMessageDialog(null, "Fornecedor deletado com sucesso!");
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao deletar o fornecedor: " + e.getMessage());
        }
    }

    // ---------- helpers ----------

    private List<Supplier> toSupplierList(FornecedorResponse[] arr) {
        List<Supplier> list = new ArrayList<>();
        if (arr != null) {
            for (FornecedorResponse r : arr) {
                list.add(r.toSupplier());
            }
        }
        return list;
    }

    private FornecedorRequest toRequest(Supplier supplier) {
        FornecedorRequest request = new FornecedorRequest();
        request.setNomeCompleto(supplier.getFullname());
        request.setCnpj(supplier.getCnpj());
        request.setEmail(supplier.getEmail());
        request.setTelefone(supplier.getPhone());
        request.setCep(supplier.getCep());
        request.setEndereco(supplier.getAddress());
        request.setNumero(supplier.getHouseNumber());
        request.setBairro(supplier.getHood());
        request.setCidade(supplier.getCity());
        request.setEstado(supplier.getState());
        request.setDataCadastro(LocalDateTime.now());
        request.setAtivo(true);
        return request;
    }  
}
