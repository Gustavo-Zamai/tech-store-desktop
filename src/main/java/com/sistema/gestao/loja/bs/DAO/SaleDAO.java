package com.sistema.gestao.loja.bs.DAO;

import com.sistema.gestao.loja.bs.connection.Connections;
import com.sistema.gestao.loja.bs.model.Customer;
import com.sistema.gestao.loja.bs.model.Sale;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class SaleDAO {

    private Connection conn;

    public SaleDAO() {
        this.conn = new Connections().getConnection();
    }

    public void save(Sale sale) {
        try {
            String query = "INSERT INTO Sale (idCustomer, saledAt, total, paymentMethod) VALUES (?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setInt(1, sale.getCustomer().getId());
            ps.setString(2, sale.getSaledAt());
            ps.setDouble(3, sale.getTotal());
            ps.setString(4, sale.getPaymentMethod());
            ps.execute();
            ps.close();

            JOptionPane.showMessageDialog(null, "Venda realizada com sucesso");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Ocorreu algum problema ao realizar a venda: \n" + e);
        }
    }

    public int LastSaleId() {
        try {
            int lastId = 0;
            String query = "SELECT MAX(id) id FROM Sale";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Sale sale = new Sale();
                sale.setId(rs.getInt("id"));
                lastId = sale.getId();
            }
            return lastId;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao acessar o ID da última venda: " + e);
        }
    }

    public List<Sale> saleHistory(LocalDate initialDate, LocalDate finalDate) {
        try {
            List<Sale> list = new ArrayList<>();
            String query = "SELECT s.id, c.fullname, DATE_FORMAT(s.saledAt, '%d/%m/%Y') AS formattedDate, "
                    + "s.paymentMethod, s.total "
                    + "FROM Sale AS s "
                    + "INNER JOIN Customer AS c ON s.idCustomer = c.id "
                    + "WHERE s.saledAt BETWEEN ? AND ?";

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, initialDate.toString());
            ps.setString(2, finalDate.toString());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Sale sale = new Sale();
                Customer customer = new Customer();

                sale.setId(rs.getInt("s.id"));
                customer.setFullname(rs.getString("c.fullname"));
                sale.setCustomer(customer);
                sale.setSaledAt(rs.getString("formattedDate"));
                sale.setPaymentMethod(rs.getString("s.paymentMethod"));
                sale.setTotal(rs.getDouble("s.total"));

                list.add(sale);
            }
            return list;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar o histórico de vendas: " + e);
        }
    }
    
    public double dailyAmount(LocalDate saleDate){
        try {
            double dailyAmount = 0;
            
            String query = "select sum(total) as Total from sale where saledAt =  ?";
            
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, saleDate.toString());
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                dailyAmount = rs.getDouble("Total");
            }
            return dailyAmount;
        } catch (SQLException e) {
            throw new RuntimeException("Erro no somatório dos valores do dia " + e);
        }
    }
}
