package com.sistema.gestao.loja.bs.api.service;

import com.sistema.gestao.loja.bs.api.ApiClient;
import com.sistema.gestao.loja.bs.api.ApiException;
import com.sistema.gestao.loja.bs.api.dto.CategoriaRequest;
import com.sistema.gestao.loja.bs.api.dto.CategoriaResponse;
import com.sistema.gestao.loja.bs.model.Category;

import javax.swing.JOptionPane;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Substitui o CategoryDAO. A API (/api/categorias) não tem endpoint de busca
 * por nome, então GetCategory/FilterCategory buscam todas e filtram aqui
 * mesmo, no desktop.
 */
public class CategoriaApiService {

    private static final String PATH = "/api/categorias";

    public void SaveCategory(Category category) {
        try {
            ApiClient.post(PATH, toRequest(category), CategoriaResponse.class);
            JOptionPane.showMessageDialog(null, "Categoria adicionada com sucesso!");
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar a categoria: " + e.getMessage());
        }
    }

    // Mantém o mesmo comportamento do DAO antigo: se não achar, devolve um
    // Category "vazio" (não null), para o chamador checar getDescription() != null.
    public Category GetCategory(String description) {
        List<Category> todas = ListCategory();
        if (todas == null) {
            return new Category();
        }
        String alvo = stripWildcards(description).trim();
        for (Category c : todas) {
            if (c.getDescription() != null && c.getDescription().equalsIgnoreCase(alvo)) {
                return c;
            }
        }
        return new Category();
    }

    public List<Category> ListCategory() {
        try {
            CategoriaResponse[] arr = ApiClient.get(PATH, CategoriaResponse[].class);
            return toCategoryList(arr);
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar as categorias: " + e.getMessage());
            return null;
        }
    }

    // Aceita tanto "nome" quanto "%nome%" (compatível com o padrão SQL LIKE que
    // as telas antigas já montavam) - o "%" é apenas removido.
    public List<Category> FilterCategory(String pattern) {
        List<Category> todas = ListCategory();
        if (todas == null) {
            return null;
        }
        String alvo = stripWildcards(pattern).trim().toLowerCase();
        List<Category> filtradas = new ArrayList<>();
        for (Category c : todas) {
            if (c.getDescription() != null && c.getDescription().toLowerCase().contains(alvo)) {
                filtradas.add(c);
            }
        }
        return filtradas;
    }

    public void EditCategory(Category category) {
        try {
            ApiClient.put(PATH + "/" + category.getId(), toRequest(category), CategoriaResponse.class);
            JOptionPane.showMessageDialog(null, "Alteração realizada com sucesso!");
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar dados da categoria: " + e.getMessage());
        }
    }

    public void DeleteCategory(Category category) {
        try {
            ApiClient.delete(PATH + "/" + category.getId());
            JOptionPane.showMessageDialog(null, "Categoria deletada com sucesso!");
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao deletar a categoria: " + e.getMessage());
        }
    }

    // ---------- helpers ----------

    private String stripWildcards(String value) {
        return value == null ? "" : value.replace("%", "");
    }

    private List<Category> toCategoryList(CategoriaResponse[] arr) {
        List<Category> list = new ArrayList<>();
        if (arr != null) {
            for (CategoriaResponse r : arr) {
                list.add(r.toCategory());
            }
        }
        return list;
    }

    private CategoriaRequest toRequest(Category category) {
        CategoriaRequest request = new CategoriaRequest();
        request.setDescricao(category.getDescription());
        request.setDataCadastro(category.getRegistrationDate() != null
                ? category.getRegistrationDate() : LocalDateTime.now());
        request.setAtivo(true);
        return request;
    }
}
