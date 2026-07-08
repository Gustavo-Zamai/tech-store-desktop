package com.sistema.gestao.loja.bs.reports;

import com.sistema.gestao.loja.bs.api.service.VendaApiService;
import com.sistema.gestao.loja.bs.model.SaleItem;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRMapCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

import javax.swing.JOptionPane;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Gera o resumo (comprovante) da última venda registrada. Chamado
 * automaticamente pelo PDV/PaymentFormulary logo depois de fechar uma venda.
 *
 * Usa JRMapCollectionDataSource porque o campo "Produto" começa com
 * maiúscula e não bate com a introspecção padrão de bean do Java.
 */
public class SaleReport {

    public SaleReport() {
        try {
            VendaApiService api = new VendaApiService();
            int idUltimaVenda = api.LastSaleId();

            List<SaleItem> itens = idUltimaVenda > 0 ? api.getSaleItems(idUltimaVenda) : null;

            List<Map<String, ?>> rows = new ArrayList<>();
            if (itens != null) {
                for (SaleItem item : itens) {
                    String produto = item.getProduct() != null ? item.getProduct().getName() : null;
                    double preco = item.getProduct() != null ? item.getProduct().getPrice() : 0;
                    String saledAt = item.getSale() != null ? item.getSale().getSaledAt() : null;

                    Map<String, Object> row = new HashMap<>();
                    row.put("id", idUltimaVenda);
                    row.put("Produto", produto);
                    row.put("price", BigDecimal.valueOf(preco));
                    row.put("quantity", item.getQuantity());
                    row.put("total", BigDecimal.valueOf(item.getTotal()));
                    row.put("saledAt", ReportUtils.parseSaledAt(saledAt));
                    rows.add(row);
                }
            }

            try (InputStream jasperStream = getClass().getResourceAsStream("/reports/SaleReport.jasper")) {
                if (jasperStream == null) {
                    throw new RuntimeException("Não encontrei /reports/SaleReport.jasper no classpath.");
                }
                JasperPrint jasperPrint = JasperFillManager.fillReport(
                        jasperStream, new HashMap<>(), new JRMapCollectionDataSource(rows));
                JasperViewer.viewReport(jasperPrint, false);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao gerar relatório: " + e.getMessage());
        }
    }
}
