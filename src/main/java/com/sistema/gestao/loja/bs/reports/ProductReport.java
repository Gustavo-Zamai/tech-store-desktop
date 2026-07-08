package com.sistema.gestao.loja.bs.reports;

import com.sistema.gestao.loja.bs.api.service.ProdutoApiService;
import com.sistema.gestao.loja.bs.model.Product;
import com.sistema.gestao.loja.bs.reports.dto.ProductReportRow;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

import javax.swing.JOptionPane;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Gera o relatório de produtos, usando ProdutoApiService no lugar do JOIN SQL
 * antigo (product + supplier + category).
 */
public class ProductReport {

    public ProductReport() {
        try {
            ProdutoApiService api = new ProdutoApiService();
            List<Product> produtos = api.ListProduct();

            List<ProductReportRow> rows = new ArrayList<>();
            if (produtos != null) {
                for (Product p : produtos) {
                    String nomeFornecedor = p.getSupplier() != null ? p.getSupplier().getFullname() : null;
                    String descricaoCategoria = p.getCategory() != null ? p.getCategory().getDescription() : null;

                    rows.add(new ProductReportRow(
                            p.getId(),
                            p.getName(),
                            BigDecimal.valueOf(p.getPrice()),
                            p.getAmount(),
                            nomeFornecedor,
                            descricaoCategoria));
                }
            }

            try (InputStream jasperStream = getClass().getResourceAsStream("/reports/ProductReport.jasper")) {
                if (jasperStream == null) {
                    throw new RuntimeException("Não encontrei /reports/ProductReport.jasper no classpath.");
                }
                JasperPrint jasperPrint = JasperFillManager.fillReport(
                        jasperStream, new HashMap<>(), new JRBeanCollectionDataSource(rows, false));
                JasperViewer.viewReport(jasperPrint, false);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao gerar relatório: " + e.getMessage());
        }
    }
}
