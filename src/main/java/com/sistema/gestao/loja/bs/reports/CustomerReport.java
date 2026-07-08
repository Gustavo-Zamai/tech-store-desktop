package com.sistema.gestao.loja.bs.reports;

import com.sistema.gestao.loja.bs.api.service.ClienteApiService;
import com.sistema.gestao.loja.bs.model.Customer;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

import javax.swing.JOptionPane;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

/**
 * Gera o relatório de clientes. Os getters de Customer já batem exatamente
 * com os campos declarados em CustomerReport.jrxml, então dá pra alimentar o
 * Jasper direto com a lista de Customer, sem precisar de uma classe adaptadora.
 */
public class CustomerReport {

    public CustomerReport() {
        try {
            ClienteApiService api = new ClienteApiService();
            List<Customer> clientes = api.ListCustomers();
            if (clientes == null) {
                clientes = new java.util.ArrayList<>();
            }

            try (InputStream jasperStream = getClass().getResourceAsStream("/reports/CustomerReport.jasper")) {
                if (jasperStream == null) {
                    throw new RuntimeException("Não encontrei /reports/CustomerReport.jasper no classpath.");
                }
                JasperPrint jasperPrint = JasperFillManager.fillReport(
                        jasperStream, new HashMap<>(), new JRBeanCollectionDataSource(clientes, false));
                JasperViewer.viewReport(jasperPrint, false);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao gerar relatório: " + e.getMessage());
        }
    }
}
