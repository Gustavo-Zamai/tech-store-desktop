package com.sistema.gestao.loja.bs.view;

import com.sistema.gestao.loja.bs.api.service.EmpresaApiService;
import com.sistema.gestao.loja.bs.model.Company;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Tela de cadastro de Empresa - inclui os dados fiscais necessários para
 * emissão de NFe/NFC-e (a validação/envio em si fica por conta da API,
 * aqui só cadastramos os campos).
 */
public class CompanyFormulary extends javax.swing.JFrame {

    private static final Color TITLE_BG = new Color(25, 25, 112);
    private static final Color TITLE_FG = new Color(255, 255, 255);
    private static final Font LABEL_FONT = new Font("SansSerif", Font.PLAIN, 12);

    private JTextField txtCod;
    private JTextField txtSearchName;
    private JTextField txtName;
    private JTextField txtTradeName;
    private JTextField txtCnpj;
    private JTextField txtEmail;
    private JTextField txtPhone;
    private JCheckBox chkActive;

    private JTextField txtCep;
    private JTextField txtAddress;
    private JTextField txtHouseNumber;
    private JTextField txtHood;
    private JTextField txtCity;
    private JTextField txtState;
    private JTextField txtIbgeCity;
    private JTextField txtIbgeState;

    private JTextField txtStateRegistration;
    private JTextField txtMunicipalRegistration;
    private JComboBox<String> cbTaxRegime;
    private JTextField txtCnae;
    private JComboBox<String> cbNfeEnvironment;
    private JTextField txtNfeSeries;
    private JTextField txtNextNfeNumber;
    private JTextField txtNfceSeries;
    private JTextField txtNextNfceNumber;

    private JTextField txtCertificatePath;
    private JPasswordField txtCertificatePassword;
    private JTextField txtCertificateExpiration;
    private JTextField txtCscId;
    private JTextField txtCscToken;

    public CompanyFormulary() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Empresa");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setSize(900, 620);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        getContentPane().setLayout(new BorderLayout());

        getContentPane().add(buildTitlePanel(), BorderLayout.NORTH);
        getContentPane().add(buildCenterPanel(), BorderLayout.CENTER);
        getContentPane().add(buildButtonPanel(), BorderLayout.SOUTH);
    }

    private JPanel buildTitlePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(TITLE_BG);
        panel.setPreferredSize(new Dimension(100, 90));

        JLabel title = new JLabel("Cadastro de Empresa", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(TITLE_FG);
        panel.add(title, BorderLayout.CENTER);

        JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchRow.setBackground(Color.WHITE);
        JLabel lblSearch = new JLabel("Nome:");
        lblSearch.setFont(LABEL_FONT);
        lblSearch.setForeground(TITLE_BG);
        txtSearchName = new JTextField(25);
        JButton btnSearch = new JButton("Pesquisar");
        btnSearch.addActionListener(e -> onSearch());
        searchRow.add(lblSearch);
        searchRow.add(txtSearchName);
        searchRow.add(btnSearch);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(panel, BorderLayout.NORTH);
        wrapper.add(searchRow, BorderLayout.SOUTH);
        return wrapper;
    }

    private JTabbedPane buildCenterPanel() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(LABEL_FONT);
        tabs.addTab("Dados Gerais", buildGeneralTab());
        tabs.addTab("Endereço", buildAddressTab());
        tabs.addTab("Dados Fiscais / NFe", buildTaxTab());
        tabs.addTab("Certificado Digital", buildCertificateTab());
        return tabs;
    }

    private JPanel buildGeneralTab() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        txtCod = new JTextField(6);
        txtCod.setEditable(false);
        txtName = new JTextField(30);
        txtTradeName = new JTextField(30);
        txtCnpj = new JTextField(20);
        txtEmail = new JTextField(25);
        txtPhone = new JTextField(18);
        chkActive = new JCheckBox("Empresa Ativa");
        chkActive.setSelected(true);
        chkActive.setBackground(Color.WHITE);
        chkActive.setFont(LABEL_FONT);

        panel.add(row("Código:", txtCod));
        panel.add(row("Razão Social:", txtName));
        panel.add(row("Nome Fantasia:", txtTradeName));
        panel.add(row("CNPJ:", txtCnpj));
        panel.add(row("E-mail:", txtEmail));
        panel.add(row("Telefone:", txtPhone));
        panel.add(rowComponent(chkActive));
        return panel;
    }

    private JPanel buildAddressTab() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        txtCep = new JTextField(12);
        txtAddress = new JTextField(30);
        txtHouseNumber = new JTextField(8);
        txtHood = new JTextField(20);
        txtCity = new JTextField(20);
        txtState = new JTextField(4);
        txtIbgeCity = new JTextField(10);
        txtIbgeState = new JTextField(6);

        panel.add(row("CEP:", txtCep));
        panel.add(row("Rua:", txtAddress));
        panel.add(row("Número:", txtHouseNumber));
        panel.add(row("Bairro:", txtHood));
        panel.add(row("Cidade:", txtCity));
        panel.add(row("Estado (UF):", txtState));
        panel.add(row("Código IBGE do Município:", txtIbgeCity));
        panel.add(row("Código IBGE do Estado:", txtIbgeState));

        JLabel hint = new JLabel("Os códigos IBGE são exigidos no XML da NFe/NFC-e (tag cMun).");
        hint.setFont(new Font("SansSerif", Font.ITALIC, 11));
        hint.setForeground(Color.GRAY);
        panel.add(rowComponent(hint));
        return panel;
    }

    private JPanel buildTaxTab() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        txtStateRegistration = new JTextField(18);
        txtMunicipalRegistration = new JTextField(18);
        cbTaxRegime = new JComboBox<>(new String[]{
                "1 - Simples Nacional",
                "2 - Simples Nacional - Excesso de Sublimite",
                "3 - Regime Normal"
        });
        txtCnae = new JTextField(12);
        cbNfeEnvironment = new JComboBox<>(new String[]{
                "2 - Homologação (testes)",
                "1 - Produção"
        });
        txtNfeSeries = new JTextField(6);
        txtNextNfeNumber = new JTextField(10);
        txtNfceSeries = new JTextField(6);
        txtNextNfceNumber = new JTextField(10);

        panel.add(row("Inscrição Estadual:", txtStateRegistration));
        panel.add(row("Inscrição Municipal:", txtMunicipalRegistration));
        panel.add(row("Regime Tributário:", cbTaxRegime));
        panel.add(row("CNAE Fiscal:", txtCnae));
        panel.add(row("Ambiente de Emissão:", cbNfeEnvironment));
        panel.add(row("Série NFe:", txtNfeSeries));
        panel.add(row("Próximo Número NFe:", txtNextNfeNumber));
        panel.add(row("Série NFC-e:", txtNfceSeries));
        panel.add(row("Próximo Número NFC-e:", txtNextNfceNumber));

        JLabel hint = new JLabel("<html>Comece pelo ambiente de <b>Homologação</b> para testar a emissão"
                + " antes de ir para Produção.</html>");
        hint.setFont(new Font("SansSerif", Font.ITALIC, 11));
        hint.setForeground(Color.GRAY);
        panel.add(rowComponent(hint));
        return panel;
    }

    private JPanel buildCertificateTab() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        txtCertificatePath = new JTextField(35);
        txtCertificatePath.setEditable(false);
        JButton btnBrowse = new JButton("Procurar...");
        btnBrowse.addActionListener(e -> onBrowseCertificate());

        JPanel pathRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        pathRow.setBackground(Color.WHITE);
        JLabel lblPath = new JLabel("Certificado (.pfx/.p12):");
        lblPath.setFont(LABEL_FONT);
        lblPath.setPreferredSize(new Dimension(180, 20));
        pathRow.add(lblPath);
        pathRow.add(txtCertificatePath);
        pathRow.add(btnBrowse);
        panel.add(pathRow);

        txtCertificatePassword = new JPasswordField(20);
        txtCertificateExpiration = new JTextField(12);
        txtCscId = new JTextField(10);
        txtCscToken = new JTextField(35);

        panel.add(row("Senha do Certificado:", txtCertificatePassword));
        panel.add(row("Validade (dd/MM/yyyy):", txtCertificateExpiration));
        panel.add(row("CSC ID (NFC-e):", txtCscId));
        panel.add(row("CSC Token (NFC-e):", txtCscToken));

        JLabel warn = new JLabel("<html><b>Atenção:</b> a senha do certificado fica salva sem criptografia."
                + " Avalie os riscos antes de usar em produção.</html>");
        warn.setFont(new Font("SansSerif", Font.ITALIC, 11));
        warn.setForeground(new Color(180, 90, 0));
        panel.add(rowComponent(warn));
        return panel;
    }

    private JPanel row(String labelText, JComponent field) {
        JPanel rowPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        rowPanel.setBackground(Color.WHITE);
        JLabel label = new JLabel(labelText);
        label.setFont(LABEL_FONT);
        label.setForeground(TITLE_BG);
        label.setPreferredSize(new Dimension(180, 20));
        rowPanel.add(label);
        rowPanel.add(field);
        return rowPanel;
    }

    private JPanel rowComponent(JComponent component) {
        JPanel rowPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        rowPanel.setBackground(Color.WHITE);
        rowPanel.add(component);
        return rowPanel;
    }

    private JPanel buildButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        panel.setBackground(Color.WHITE);

        JButton btnSave = new JButton("Salvar");
        btnSave.addActionListener(e -> onSave());
        JButton btnEdit = new JButton("Editar");
        btnEdit.addActionListener(e -> onEdit());
        JButton btnDelete = new JButton("Apagar");
        btnDelete.addActionListener(e -> onDelete());
        JButton btnClear = new JButton("Limpar");
        btnClear.addActionListener(e -> clearFields());

        panel.add(btnSave);
        panel.add(btnEdit);
        panel.add(btnDelete);
        panel.add(btnClear);
        return panel;
    }

    // ---------- ações ----------

    private void onSave() {
        try {
            Company company = collectFromFields();
            EmpresaApiService api = new EmpresaApiService();
            api.SaveCompany(company);
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Verifique os campos numéricos (número, séries, etc).");
        }
    }

    private void onEdit() {
        if (txtCod.getText().isBlank()) {
            JOptionPane.showMessageDialog(null, "Busque uma empresa antes de editar.");
            return;
        }
        try {
            Company company = collectFromFields();
            company.setId(Integer.parseInt(txtCod.getText()));
            EmpresaApiService api = new EmpresaApiService();
            api.EditCompany(company);
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Verifique os campos numéricos (número, séries, etc).");
        }
    }

    private void onDelete() {
        if (txtCod.getText().isBlank()) {
            JOptionPane.showMessageDialog(null, "Busque uma empresa antes de apagar.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(null, "Deseja realmente apagar essa empresa?");
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        Company company = new Company();
        company.setId(Integer.parseInt(txtCod.getText()));
        EmpresaApiService api = new EmpresaApiService();
        api.DeleteCompany(company);
        clearFields();
    }

    private void onSearch() {
        EmpresaApiService api = new EmpresaApiService();
        Company company = api.GetCompany(txtSearchName.getText());
        if (company.getName() == null) {
            JOptionPane.showMessageDialog(null, "Empresa não encontrada!");
            return;
        }
        fillFields(company);
    }

    private void onBrowseCertificate() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                "Certificado digital (*.pfx, *.p12)", "pfx", "p12"));
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            txtCertificatePath.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    // ---------- helpers de coleta/preenchimento ----------

    private Company collectFromFields() {
        Company c = new Company();
        c.setName(txtName.getText());
        c.setTradeName(txtTradeName.getText());
        c.setCnpj(txtCnpj.getText());
        c.setEmail(txtEmail.getText());
        c.setPhone(txtPhone.getText());
        c.setActive(chkActive.isSelected());

        c.setCep(txtCep.getText());
        c.setAddress(txtAddress.getText());
        c.setHouseNumber(txtHouseNumber.getText().isBlank() ? 0 : Integer.parseInt(txtHouseNumber.getText()));
        c.setHood(txtHood.getText());
        c.setCity(txtCity.getText());
        c.setState(txtState.getText());
        c.setIbgeCityCode(txtIbgeCity.getText());
        c.setIbgeStateCode(txtIbgeState.getText());

        c.setStateRegistration(txtStateRegistration.getText());
        c.setMunicipalRegistration(txtMunicipalRegistration.getText());
        c.setTaxRegime(firstDigit(cbTaxRegime.getSelectedItem()));
        c.setCnae(txtCnae.getText());
        c.setNfeEnvironment(firstDigit(cbNfeEnvironment.getSelectedItem()));
        c.setNfeSeries(parseIntOrNull(txtNfeSeries.getText()));
        c.setNextNfeNumber(parseIntOrNull(txtNextNfeNumber.getText()));
        c.setNfceSeries(parseIntOrNull(txtNfceSeries.getText()));
        c.setNextNfceNumber(parseIntOrNull(txtNextNfceNumber.getText()));

        c.setCertificatePath(txtCertificatePath.getText());
        c.setCertificatePassword(new String(txtCertificatePassword.getPassword()));
        c.setCertificateExpiration(parseDateOrNull(txtCertificateExpiration.getText()));
        c.setCscId(txtCscId.getText());
        c.setCscToken(txtCscToken.getText());

        return c;
    }

    private void fillFields(Company c) {
        txtCod.setText(String.valueOf(c.getId()));
        txtName.setText(c.getName());
        txtTradeName.setText(c.getTradeName());
        txtCnpj.setText(c.getCnpj());
        txtEmail.setText(c.getEmail());
        txtPhone.setText(c.getPhone());
        chkActive.setSelected(c.isActive());

        txtCep.setText(c.getCep());
        txtAddress.setText(c.getAddress());
        txtHouseNumber.setText(String.valueOf(c.getHouseNumber()));
        txtHood.setText(c.getHood());
        txtCity.setText(c.getCity());
        txtState.setText(c.getState());
        txtIbgeCity.setText(c.getIbgeCityCode());
        txtIbgeState.setText(c.getIbgeStateCode());

        txtStateRegistration.setText(c.getStateRegistration());
        txtMunicipalRegistration.setText(c.getMunicipalRegistration());
        selectByFirstDigit(cbTaxRegime, c.getTaxRegime());
        txtCnae.setText(c.getCnae());
        selectByFirstDigit(cbNfeEnvironment, c.getNfeEnvironment());
        txtNfeSeries.setText(c.getNfeSeries() != null ? String.valueOf(c.getNfeSeries()) : "");
        txtNextNfeNumber.setText(c.getNextNfeNumber() != null ? String.valueOf(c.getNextNfeNumber()) : "");
        txtNfceSeries.setText(c.getNfceSeries() != null ? String.valueOf(c.getNfceSeries()) : "");
        txtNextNfceNumber.setText(c.getNextNfceNumber() != null ? String.valueOf(c.getNextNfceNumber()) : "");

        txtCertificatePath.setText(c.getCertificatePath());
        txtCertificatePassword.setText(""); // nunca vem preenchida (a API não devolve)
        txtCertificateExpiration.setText(formatDateOrEmpty(c.getCertificateExpiration()));
        txtCscId.setText(c.getCscId());
        txtCscToken.setText(c.getCscToken());
    }

    // Chamado pelo CompanyList ao abrir uma empresa existente para edição.
    public void preencherParaEdicao(Company company) {
        fillFields(company);
    }

    private void clearFields() {
        txtCod.setText("");
        txtSearchName.setText("");
        txtName.setText("");
        txtTradeName.setText("");
        txtCnpj.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        chkActive.setSelected(true);

        txtCep.setText("");
        txtAddress.setText("");
        txtHouseNumber.setText("");
        txtHood.setText("");
        txtCity.setText("");
        txtState.setText("");
        txtIbgeCity.setText("");
        txtIbgeState.setText("");

        txtStateRegistration.setText("");
        txtMunicipalRegistration.setText("");
        cbTaxRegime.setSelectedIndex(0);
        txtCnae.setText("");
        cbNfeEnvironment.setSelectedIndex(0);
        txtNfeSeries.setText("");
        txtNextNfeNumber.setText("");
        txtNfceSeries.setText("");
        txtNextNfceNumber.setText("");

        txtCertificatePath.setText("");
        txtCertificatePassword.setText("");
        txtCertificateExpiration.setText("");
        txtCscId.setText("");
        txtCscToken.setText("");
    }

    // ---------- utilitários ----------

    private Integer firstDigit(Object comboValue) {
        if (comboValue == null) {
            return null;
        }
        String text = comboValue.toString();
        try {
            return Integer.parseInt(text.substring(0, 1));
        } catch (Exception e) {
            return null;
        }
    }

    private void selectByFirstDigit(JComboBox<String> combo, Integer digit) {
        if (digit == null) {
            combo.setSelectedIndex(0);
            return;
        }
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).startsWith(String.valueOf(digit))) {
                combo.setSelectedIndex(i);
                return;
            }
        }
        combo.setSelectedIndex(0);
    }

    private Integer parseIntOrNull(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private LocalDateTime parseDateOrNull(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        try {
            return java.time.LocalDate.parse(text.trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy")).atStartOfDay();
        } catch (Exception e) {
            return null;
        }
    }

    private String formatDateOrEmpty(LocalDateTime date) {
        if (date == null) {
            return "";
        }
        return date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }
}
