package com.sistema.gestao.loja.bs.reports;

import com.sistema.gestao.loja.bs.api.service.CategoriaApiService;
import com.sistema.gestao.loja.bs.model.Category;
import com.sistema.gestao.loja.bs.reports.dto.CategoryReportRow;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

import javax.swing.JOptionPane;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Gera o relatório de categorias. Antes buscava os dados direto do MySQL via
 * JDBC; agora busca pela API (CategoriaApiService) e alimenta o Jasper com um
 * JRBeanCollectionDataSource, sem precisar de conexão com banco nenhuma.
 */
public class CategoryReport {

    public CategoryReport() {
        try {
            CategoriaApiService api = new CategoriaApiService();
            List<Category> categorias = api.ListCategory();

            List<CategoryReportRow> rows = new ArrayList<>();
            if (categorias != null) {
                for (Category c : categorias) {
                    rows.add(new CategoryReportRow(c.getId(), c.getDescription()));
                }
            }

            try (InputStream jasperStream = getClass().getResourceAsStream("/reports/CategoryReport.jasper")) {
                if (jasperStream == null) {
                    throw new RuntimeException("Não encontrei /reports/CategoryReport.jasper no classpath.");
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
