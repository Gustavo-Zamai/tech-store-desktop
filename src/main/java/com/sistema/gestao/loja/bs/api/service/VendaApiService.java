/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistema.gestao.loja.bs.api.service;

import com.sistema.gestao.loja.bs.api.ApiClient;
import com.sistema.gestao.loja.bs.api.ApiException;
import com.sistema.gestao.loja.bs.api.dto.ItemVendaRequest;
import com.sistema.gestao.loja.bs.api.dto.VendaRequest;
import com.sistema.gestao.loja.bs.api.dto.VendaResponse;
import com.sistema.gestao.loja.bs.model.Sale;
import com.sistema.gestao.loja.bs.model.SaleItem;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author gusta
 */
public class VendaApiService {
     private static final String PATH = "/api/vendas";

    // ---------- criar venda ----------
    public void save(Sale sale, List<SaleItem> itens) {
        try {
            VendaRequest request = new VendaRequest();
            request.setIdCliente(sale.getCustomer().getId());
            request.setIdFuncionario(1); // TODO: Pegar do usuário logado
            request.setMetodoPagamento(sale.getPaymentMethod());

            List<ItemVendaRequest> itensRequest = new ArrayList<>();
            for (SaleItem item : itens) {
                ItemVendaRequest itemReq = new ItemVendaRequest();
                itemReq.setIdProduto(item.getProduct().getId());
                itemReq.setQuantidade(item.getQuantity());
                itensRequest.add(itemReq);
            }
            request.setItens(itensRequest);

            VendaResponse response = ApiClient.post(PATH, request, VendaResponse.class);
            JOptionPane.showMessageDialog(null, "Venda realizada com sucesso!");

        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Ocorreu algum problema ao realizar a venda: " + e.getMessage());
        }
    }

    // ---------- buscar última venda ----------
    public int LastSaleId() {
        try {
            VendaResponse[] arr = ApiClient.get(PATH, VendaResponse[].class);
            if (arr != null && arr.length > 0) {
                int lastId = 0;
                for (VendaResponse r : arr) {
                    if (r.getId() > lastId) {
                        lastId = r.getId();
                    }
                }
                return lastId;
            }
            return 0;
        } catch (ApiException e) {
            throw new RuntimeException("Erro ao acessar o ID da última venda: " + e);
        }
    }

    // ---------- histórico de vendas ----------
    public List<Sale> saleHistory(LocalDate initialDate, LocalDate finalDate) {
        try {
            // A API espera LocalDateTime completo (ISO_DATE_TIME), não só a data.
            // Cobrimos o dia inteiro do início até o fim do último dia (23:59:59).
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
            String inicio = initialDate.atStartOfDay().format(formatter);
            String fim = finalDate.atTime(23, 59, 59).format(formatter);

            VendaResponse[] arr = ApiClient.get(PATH + "/periodo?inicio=" + inicio + "&fim=" + fim, VendaResponse[].class);
            List<Sale> list = new ArrayList<>();
            if (arr != null) {
                for (VendaResponse r : arr) {
                    list.add(r.toSale());
                }
            }
            return list;
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar o histórico de vendas: " + e.getMessage());
            return null;
        }
    }

    // ---------- total do dia ----------
    public double dailyAmount(LocalDate saleDate) {
        try {
            // Mesmo ajuste do saleHistory: precisa de LocalDateTime completo, e o
            // intervalo tem que cobrir o dia inteiro (00:00:00 até 23:59:59),
            // senão a busca não retorna nenhuma venda.
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
            String inicio = saleDate.atStartOfDay().format(formatter);
            String fim = saleDate.atTime(23, 59, 59).format(formatter);

            VendaResponse[] arr = ApiClient.get(PATH + "/periodo?inicio=" + inicio + "&fim=" + fim, VendaResponse[].class);
            double total = 0;
            if (arr != null) {
                for (VendaResponse r : arr) {
                    total += r.getTotal() != null ? r.getTotal().doubleValue() : 0;
                }
            }
            return total;
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar o total do dia: " + e.getMessage());
            return 0;
        }
    }

    // ---------- buscar venda por ID ----------
    public Sale getSaleById(int id) {
        try {
            VendaResponse response = ApiClient.get(PATH + "/" + id, VendaResponse.class);
            return response.toSale();
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar a venda: " + e.getMessage());
            return null;
        }
    }

    // ---------- listar itens de uma venda ----------
    public List<SaleItem> getSaleItems(int idVenda) {
        try {
            VendaResponse response = ApiClient.get(PATH + "/" + idVenda, VendaResponse.class);
            List<SaleItem> list = new ArrayList<>();

            if (response != null && response.getItens() != null) {
                // Reaproveita o toSale() já existente, que preenche cliente,
                // funcionário, data e forma de pagamento - em vez de montar um
                // Sale incompleto na mão (como era feito antes).
                Sale sale = response.toSale();

                for (com.sistema.gestao.loja.bs.api.dto.ItemVendaResponse itemResp : response.getItens()) {
                    SaleItem item = new SaleItem();
                    item.setId(itemResp.getId());

                    com.sistema.gestao.loja.bs.model.Product product = new com.sistema.gestao.loja.bs.model.Product();
                    product.setId(itemResp.getIdProduto());
                    product.setName(itemResp.getNomeProduto());
                    item.setProduct(product);

                    item.setQuantity(itemResp.getQuantidade());
                    double itemTotal = itemResp.getTotal() != null ? itemResp.getTotal().doubleValue() : 0;
                    item.setTotal(itemTotal);

                    // A API não devolve o preço unitário do item, só o total.
                    // Aproximamos dividindo total/quantidade (não é o preço
                    // "oficial" cadastrado no produto, é o preço praticado
                    // naquela venda especificamente).
                    int quantidade = itemResp.getQuantidade() != null ? itemResp.getQuantidade() : 0;
                    product.setPrice(quantidade > 0 ? itemTotal / quantidade : 0);

                    item.setSale(sale);

                    list.add(item);
                }
            }
            return list;
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar itens da venda: " + e.getMessage());
            return null;
        }
    }
}
