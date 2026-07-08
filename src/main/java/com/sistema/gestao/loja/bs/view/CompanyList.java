package com.sistema.gestao.loja.bs.view;

import com.sistema.gestao.loja.bs.api.service.EmpresaApiService;
import com.sistema.gestao.loja.bs.model.Company;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Lista/busca/apaga empresas cadastradas. Duplo clique numa linha abre o
 * cadastro (CompanyFormulary) já buscado para edição.
 */
public class CompanyList extends javax.swing.JFrame {

    private static final Color TITLE_BG = new Color(25, 25, 112);
    private static final Font LABEL_FONT = new Font("SansSerif", Font.PLAIN, 12);

    private JTextField txtSearchName;
    private JTable table;
    private DefaultTableModel tableModel;

    public CompanyList() {
        initComponents();
        listCompanies();
    }

    private void initComponents() {
        setTitle("Empresas");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        getContentPane().setLayout(new BorderLayout());

        getContentPane().add(buildTitlePanel(), BorderLayout.NORTH);
        getContentPane().add(buildTablePanel(), BorderLayout.CENTER);
        getContentPane().add(buildButtonPanel(), BorderLayout.SOUTH);
    }

    private JPanel buildTitlePanel() {
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(TITLE_BG);
        titlePanel.setPreferredSize(new Dimension(100, 90));
        JLabel title = new JLabel("Empresas", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        titlePanel.add(title, BorderLayout.CENTER);

        JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchRow.setBackground(Color.WHITE);
        JLabel lblSearch = new JLabel("Nome:");
        lblSearch.setFont(LABEL_FONT);
        lblSearch.setForeground(TITLE_BG);
        txtSearchName = new JTextField(25);
        txtSearchName.addActionListener(e -> onSearch());
        JButton btnSearch = new JButton("Pesquisar");
        btnSearch.addActionListener(e -> onSearch());
        searchRow.add(lblSearch);
        searchRow.add(txtSearchName);
        searchRow.add(btnSearch);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(titlePanel, BorderLayout.NORTH);
        wrapper.add(searchRow, BorderLayout.SOUTH);
        return wrapper;
    }

    private JScrollPane buildTablePanel() {
        tableModel = new DefaultTableModel(
                new Object[]{"Código", "Razão Social", "Nome Fantasia", "CNPJ", "Cidade", "Estado", "Ativa"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setFont(LABEL_FONT);
        table.setRowHeight(22);
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    openSelectedForEdit();
                }
            }
        });
        return new JScrollPane(table);
    }

    private JPanel buildButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        panel.setBackground(Color.WHITE);

        JButton btnNew = new JButton("Nova Empresa");
        btnNew.addActionListener(e -> new CompanyFormulary().setVisible(true));

        JButton btnEdit = new JButton("Editar Selecionada");
        btnEdit.addActionListener(e -> openSelectedForEdit());

        JButton btnDelete = new JButton("Apagar Selecionada");
        btnDelete.addActionListener(e -> onDeleteSelected());

        JButton btnRefresh = new JButton("Atualizar Lista");
        btnRefresh.addActionListener(e -> listCompanies());

        panel.add(btnNew);
        panel.add(btnEdit);
        panel.add(btnDelete);
        panel.add(btnRefresh);
        return panel;
    }

    private void listCompanies() {
        EmpresaApiService api = new EmpresaApiService();
        List<Company> list = api.ListCompany();
        fillTable(list);
    }

    private void onSearch() {
        String name = txtSearchName.getText();
        if (name.isBlank()) {
            listCompanies();
            return;
        }
        EmpresaApiService api = new EmpresaApiService();
        List<Company> list = api.FilterCompany(name);
        fillTable(list);
    }

    private void fillTable(List<Company> list) {
        tableModel.setRowCount(0);
        if (list == null) {
            return;
        }
        for (Company c : list) {
            tableModel.addRow(new Object[]{
                    c.getId(),
                    c.getName(),
                    c.getTradeName(),
                    c.getCnpj(),
                    c.getCity(),
                    c.getState(),
                    c.isActive() ? "Sim" : "Não"
            });
        }
    }

    private void openSelectedForEdit() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(null, "Selecione uma empresa na tabela.");
            return;
        }
        int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        EmpresaApiService api = new EmpresaApiService();
        Company company = api.GetCompanyById(id);
        if (company == null) {
            return;
        }
        CompanyFormulary formulary = new CompanyFormulary();
        formulary.setVisible(true);
        formulary.preencherParaEdicao(company);
    }

    private void onDeleteSelected() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(null, "Selecione uma empresa na tabela.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(null, "Deseja realmente apagar essa empresa?");
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        Company company = new Company();
        company.setId(id);
        EmpresaApiService api = new EmpresaApiService();
        api.DeleteCompany(company);
        listCompanies();
    }
}
