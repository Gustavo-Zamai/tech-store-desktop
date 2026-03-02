package com.sistema.gestao.loja.bs.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Connections {
    final private String URL = "jdbc:mysql://localhost:3306/bsstoresystem";
    final private String USER = "root";
    final private String PASSWORD = "Etecfg1c";
    
    public Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        }
        return null;
    }
}
