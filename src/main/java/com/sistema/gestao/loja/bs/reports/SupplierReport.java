package com.sistema.gestao.loja.bs.reports;

import com.sistema.gestao.loja.bs.api.service.FornecedorApiService;
import com.sistema.gestao.loja.bs.model.Supplier;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRMapCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

import javax.swing.JOptionPane;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Gera o relatório de fornecedores. O arquivo compilado se chama
 * SupplierReport.jasper aqui (era SupReport.jasper no projeto antigo).
 *
 * Usa JRMapCollectionDataSource pelo mesmo motivo do EmployeeReport: o campo
 * "Endereço" começa com maiúscula e não bate com a introspecção padrão de
 * bean do Java (que sempre gera "endereço", minúsculo, a partir do getter).
 */
public class SupplierReport {

    public SupplierReport() {
        try {
            FornecedorApiService api = new FornecedorApiService();
            List<Supplier> fornecedores = api.ListSupplier();

            List<Map<String, ?>> rows = new ArrayList<>();
            if (fornecedores != null) {
                for (Supplier s : fornecedores) {
                    Map<String, Object> row = new HashMap<>();
                    row.put("id", s.getId());
                    row.put("fullname", s.getFullname());
                    row.put("email", s.getEmail());
                    row.put("Endereço", montarEndereco(s));
                    rows.add(row);
                }
            }

            try (InputStream jasperStream = getClass().getResourceAsStream("/reports/SupplierReport.jasper")) {
                if (jasperStream == null) {
                    throw new RuntimeException("Não encontrei /reports/SupplierReport.jasper no classpath.");
                }
                JasperPrint jasperPrint = JasperFillManager.fillReport(
                        jasperStream, new HashMap<>(), new JRMapCollectionDataSource(rows));
                JasperViewer.viewReport(jasperPrint, false);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao gerar relatório: " + e.getMessage());
        }
    }

    private String montarEndereco(Supplier s) {
        return String.format("%s, %d, %s, %s-%s",
                nullToEmpty(s.getAddress()), s.getHouseNumber(), nullToEmpty(s.getHood()),
                nullToEmpty(s.getCity()), nullToEmpty(s.getState()));
    }

    private String nullToEmpty(String s) {
        return s != null ? s : "";
    }
}
