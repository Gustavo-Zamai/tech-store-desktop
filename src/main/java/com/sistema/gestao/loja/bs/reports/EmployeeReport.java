package com.sistema.gestao.loja.bs.reports;

import com.sistema.gestao.loja.bs.api.service.FuncionarioApiService;
import com.sistema.gestao.loja.bs.model.Employee;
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
 * Gera o relatório de funcionários. Usa o EmployeeReport.jasper (mantive
 * apenas este nome; o antigo EmpReport.jasper era um design idêntico e
 * duplicado - foi descontinuado).
 *
 * Usa JRMapCollectionDataSource (em vez de JRBeanCollectionDataSource) porque
 * o campo "Endereço" começa com maiúscula, e a introspecção padrão de bean do
 * Java sempre transforma "getEndereço()" em propriedade "endereço" (minúscula)
 * - nunca bate com o nome exato do campo no relatório. Com Map, a busca é
 * pela chave exata, sem essa regra de capitalização.
 */
public class EmployeeReport {

    public EmployeeReport() {
        try {
            FuncionarioApiService api = new FuncionarioApiService();
            List<Employee> funcionarios = api.ListEmployee();

            List<Map<String, ?>> rows = new ArrayList<>();
            if (funcionarios != null) {
                for (Employee e : funcionarios) {
                    Map<String, Object> row = new HashMap<>();
                    row.put("id", e.getId());
                    row.put("fullname", e.getFullname());
                    row.put("position", e.getPosition());
                    row.put("Endereço", montarEndereco(e));
                    rows.add(row);
                }
            }

            try (InputStream jasperStream = getClass().getResourceAsStream("/reports/EmployeeReport.jasper")) {
                if (jasperStream == null) {
                    throw new RuntimeException("Não encontrei /reports/EmployeeReport.jasper no classpath.");
                }
                JasperPrint jasperPrint = JasperFillManager.fillReport(
                        jasperStream, new HashMap<>(), new JRMapCollectionDataSource(rows));
                JasperViewer.viewReport(jasperPrint, false);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao gerar relatório: " + e.getMessage());
        }
    }

    // Reproduz o mesmo formato da query SQL antiga:
    // concat(address, ", ", houseNumber, ", ", hood, ", ", city, "-", state)
    private String montarEndereco(Employee e) {
        return String.format("%s, %d, %s, %s-%s",
                nullToEmpty(e.getAddress()), e.getHouseNumber(), nullToEmpty(e.getHood()),
                nullToEmpty(e.getCity()), nullToEmpty(e.getState()));
    }

    private String nullToEmpty(String s) {
        return s != null ? s : "";
    }
}
