package com.sistema.gestao.loja.bs.api.service;

import com.sistema.gestao.loja.bs.api.ApiClient;
import com.sistema.gestao.loja.bs.api.ApiException;
import com.sistema.gestao.loja.bs.api.dto.ProdutoRequest;
import com.sistema.gestao.loja.bs.api.dto.ProdutoResponse;
import com.sistema.gestao.loja.bs.model.Product;

import javax.swing.JOptionPane;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Substitui o ProductDAO. Mesma "assinatura de comportamento" (mostra os mesmos
 * JOptionPane de sucesso/erro), mas por baixo dos panos chama a tech-store-api
 * via ApiClient em vez de falar direto com o MySQL.
 */
public class ProdutoApiService {

    private static final String PATH = "/api/produtos";

    // ---------- criar ----------
    public Product SaveProduct(Product product) {
        try {
            ProdutoRequest request = toRequest(product);
            ProdutoResponse response = ApiClient.post(PATH, request, ProdutoResponse.class);
            JOptionPane.showMessageDialog(null, "Produto foi adicionado com sucesso!");
            return response.toProduct();
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar o produto: " + e.getMessage());
            return null;
        }
    }

    // ---------- buscar por id ----------
    public Product GetProductById(int id) {
        try {
            ProdutoResponse response = ApiClient.get(PATH + "/" + id, ProdutoResponse.class);
            return response.toProduct();
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar o produto informado: " + e.getMessage());
            return null;
        }
    }

    // ---------- buscar por nome (equivalente ao antigo GetProduct(String)) ----------
    // A API não tem um endpoint de "produto exato por nome", só busca por nome
    // parcial (/buscar?nome=), que devolve uma lista. Pegamos o primeiro resultado
    // para manter o mesmo comportamento de "um produto só" que a tela espera.
    public Product GetProduct(String productName) {
        List<Product> encontrados = FilterProducts(productName);
        if (encontrados != null && !encontrados.isEmpty()) {
            return encontrados.get(0);
        }
        return null;
    }

    // ---------- listar todos ----------
    public List<Product> ListProduct() {
        try {
            ProdutoResponse[] arr = ApiClient.get(PATH, ProdutoResponse[].class);
            return toProductList(arr);
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar os produtos: " + e.getMessage());
            return null;
        }
    }

    // ---------- filtrar por nome ----------
    public List<Product> FilterProducts(String productName) {
        try {
            String query = java.net.URLEncoder.encode(productName, java.nio.charset.StandardCharsets.UTF_8);
            ProdutoResponse[] arr = ApiClient.get(PATH + "/buscar?nome=" + query, ProdutoResponse[].class);
            return toProductList(arr);
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar os produtos: " + e.getMessage());
            return null;
        }
    }

    // ---------- editar ----------
    public Product EditProduct(Product product) {
        try {
            ProdutoRequest request = toRequest(product);
            ProdutoResponse response = ApiClient.put(PATH + "/" + product.getId(), request, ProdutoResponse.class);
            JOptionPane.showMessageDialog(null, "Alteração realizada com sucesso!");
            return response.toProduct();
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao realizar atualização de produto: " + e.getMessage());
            return null;
        }
    }

    // ---------- deletar ----------
    public void DeleteProduct(Product product) {
        try {
            ApiClient.delete(PATH + "/" + product.getId());
            JOptionPane.showMessageDialog(null, "Produto deletado com sucesso!");
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao deletar o produto: " + e.getMessage());
        }
    }

    // ---------- estoque ----------
    // A API só tem PUT completo (precisa reenviar o ProdutoRequest inteiro), então
    // buscamos o produto atual, alteramos a quantidade e reenviamos tudo.
    public void addOnStock(int id, int newQuantity) {
        atualizarQuantidade(id, newQuantity, true);
    }

    public void removeOnStock(int newQuantity, int id) {
        atualizarQuantidade(id, newQuantity, false);
    }

    private void atualizarQuantidade(int id, int newQuantity, boolean mostrarMensagem) {
        try {
            ProdutoResponse atual = ApiClient.get(PATH + "/" + id, ProdutoResponse.class);
            atual.setQuantidade(newQuantity);

            ProdutoRequest request = new ProdutoRequest();
            request.setNome(atual.getNome());
            request.setDescricao(atual.getDescricao());
            request.setPrecoVenda(atual.getPrecoVenda());
            request.setPrecoCompra(atual.getPrecoCompra());
            request.setQuantidade(atual.getQuantidade());
            request.setIdFornecedor(atual.getIdFornecedor());
            request.setIdCategoria(atual.getIdCategoria());
            request.setQuantidadeMinima(atual.getQuantidadeMinima());
            request.setDataCadastro(atual.getDataCadastro());
            request.setAtivo(atual.isAtivo());

            ApiClient.put(PATH + "/" + id, request, ProdutoResponse.class);

            if (mostrarMensagem) {
                JOptionPane.showMessageDialog(null, "Estoque atualizado com sucesso!");
            }
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar o estoque: " + e.getMessage());
        }
    }

    public int amountInStock(int id) {
        try {
            ProdutoResponse response = ApiClient.get(PATH + "/" + id, ProdutoResponse.class);
            return response.getQuantidade() != null ? response.getQuantidade() : 0;
        } catch (ApiException e) {
            throw new RuntimeException("Erro ao acessar a quantidade de produtos em estoque: " + e.getMessage(), e);
        }
    }

    // ---------- estoque baixo (novo, a API já oferece de graça) ----------
    public List<Product> ListLowStock(int quantidade) {
        try {
            ProdutoResponse[] arr = ApiClient.get(PATH + "/estoque-baixo?quantidade=" + quantidade, ProdutoResponse[].class);
            return toProductList(arr);
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar estoque baixo: " + e.getMessage());
            return null;
        }
    }

    // ---------- helpers ----------

    private List<Product> toProductList(ProdutoResponse[] arr) {
        List<Product> list = new ArrayList<>();
        if (arr != null) {
            for (ProdutoResponse r : arr) {
                list.add(r.toProduct());
            }
        }
        return list;
    }

    private ProdutoRequest toRequest(Product product) {
        ProdutoRequest request = new ProdutoRequest();
        request.setNome(product.getName());
        request.setDescricao(product.getDescription());
        request.setPrecoVenda(BigDecimal.valueOf(product.getPrice()));
        request.setPrecoCompra(BigDecimal.valueOf(product.getPurchasePrice()));
        request.setQuantidade(product.getAmount());
        request.setIdFornecedor(product.getSupplier() != null ? product.getSupplier().getId() : null);
        request.setIdCategoria(product.getCategory() != null ? product.getCategory().getId() : null);
        request.setQuantidadeMinima(product.getMinimumStock());
        request.setDataCadastro(product.getRegistrationDate() != null
                ? product.getRegistrationDate() : java.time.LocalDateTime.now());
        request.setAtivo(product.isActive());
        request.setNcm(product.getNcm());
        request.setCfop(product.getCfop());
        request.setCest(product.getCest());
        request.setUnidadeComercial(product.getCommercialUnit());
        request.setUnidadeTributavel(product.getTaxableUnit());
        request.setGtinEan(product.getGtinEan());
        request.setOrigemMercadoria(product.getOrigin());
        request.setCstCsosnIcms(product.getIcmsCstCsosn());
        request.setAliquotaIcms(product.getIcmsRate());
        request.setCstPis(product.getPisCst());
        request.setAliquotaPis(product.getPisRate());
        request.setCstCofins(product.getCofinsCst());
        request.setAliquotaCofins(product.getCofinsRate());
        return request;
    }
}
