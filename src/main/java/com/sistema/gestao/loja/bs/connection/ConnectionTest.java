package com.sistema.gestao.loja.bs.connection;

import java.awt.HeadlessException;
import javax.swing.JOptionPane;

public class ConnectionTest {

    public static void main(String[] args) {
        try {
            new Connections().getConnection();
            JOptionPane.showMessageDialog(null, "Conectado com sucesso ao Banco de Dados!");
        } catch (HeadlessException e) {
            JOptionPane.showMessageDialog(null, "Erro ao se conectar: " + e.getMessage());
        }

    }

}
