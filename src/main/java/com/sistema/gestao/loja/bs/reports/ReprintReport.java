package com.sistema.gestao.loja.bs.reports;

import com.sistema.gestao.loja.bs.api.service.VendaApiService;
import com.sistema.gestao.loja.bs.model.Sale;
import com.sistema.gestao.loja.bs.model.SaleItem;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRMapCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Reimpressão de uma venda específica (usado no botão "Imprimir" do Histórico
 * de Vendas). Busca os dados pela API e monta o datasource em Java - a query
 * SQL que estava embutida no .jrxml não é mais usada (o JasperReports ignora
 * o queryString quando um JRDataSource é passado).
 *
 * Usa JRMapCollectionDataSource porque os campos "Cliente" e "Vendedor"
 * começam com maiúscula e não batem com a introspecção padrão de bean do
 * Java (que sempre gera "cliente"/"vendedor", minúsculos, a partir do getter).
 */
public class ReprintReport {

    public ReprintReport(int id) {
        try {
            VendaApiService api = new VendaApiService();
            List<SaleItem> itens = api.getSaleItems(id);

            List<Map<String, ?>> rows = new ArrayList<>();
            if (itens != null) {
                for (SaleItem item : itens) {
                    Sale sale = item.getSale();
                    String cliente = sale != null && sale.getCustomer() != null ? sale.getCustomer().getFullname() : null;
                    String vendedor = sale != null ? sale.getEmployeeName() : null;
                    String saledAt = sale != null ? sale.getSaledAt() : null;
                    String produto = item.getProduct() != null ? item.getProduct().getName() : null;
                    double preco = item.getProduct() != null ? item.getProduct().getPrice() : 0;

                    Map<String, Object> row = new HashMap<>();
                    row.put("id", item.getId());
                    row.put("idSale", id);
                    row.put("Cliente", cliente);
                    row.put("Vendedor", vendedor);
                    row.put("productName", produto);
                    row.put("price", BigDecimal.valueOf(preco));
                    row.put("quantity", item.getQuantity());
                    row.put("total", BigDecimal.valueOf(item.getTotal()));
                    row.put("saledAt", ReportUtils.parseSaledAt(saledAt));
                    rows.add(row);
                }
            }

            try (InputStream jasperStream = getClass().getResourceAsStream("/reports/ReprintReport.jasper")) {
                if (jasperStream == null) {
                    throw new RuntimeException("Não encontrei /reports/ReprintReport.jasper no classpath.");
                }
                JasperPrint jasperPrint = JasperFillManager.fillReport(
                        jasperStream, new HashMap<>(), new JRMapCollectionDataSource(rows));
                JasperViewer jv = new JasperViewer(jasperPrint, false);
                jv.setExtendedState(JFrame.MAXIMIZED_BOTH);
                jv.setVisible(true);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao gerar relatório: " + e.getMessage());
        }
    }
}
