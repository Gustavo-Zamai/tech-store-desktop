package com.sistema.gestao.loja.bs.DAO;

import com.sistema.gestao.loja.bs.connection.Connections;
import com.sistema.gestao.loja.bs.model.Supplier;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class SupplierDAO {

    private Connection conn;

    // Constructor to connect into DB
    public SupplierDAO() {
        this.conn = new Connections().getConnection();
    }

    // insert method
    public void SaveSupplier(Supplier supplier) {
        try {
            // create sql query
            String query = "INSERT INTO Supplier (fullname, cnpj, email, phone, cep, address, houseNumber, hood, city, state) "
                    + "VALUES (?,?,?,?,?,?,?,?,?,?)";

            // prepare connection with DB 
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, supplier.getFullname());
            ps.setString(2, supplier.getCnpj());
            ps.setString(3, supplier.getEmail());
            ps.setString(4, supplier.getPhone());
            ps.setString(5, supplier.getCep());
            ps.setString(6, supplier.getAddress());
            ps.setInt(7, supplier.getHouseNumber());
            ps.setString(8, supplier.getHood());
            ps.setString(9, supplier.getCity());
            ps.setString(10, supplier.getState());

            // execute sql query
            ps.execute();

            // close connection to DB
            ps.close();

            JOptionPane.showMessageDialog(null, "Fornecedor cadastrado com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar o fornecedor: " + e.getMessage());
        }
    }

    // get a customer by name
    public Supplier GetSupplier(String fullname) {
        try {
            // create sql query
            String query = "SELECT * FROM Supplier WHERE fullname = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, fullname);
            ResultSet rs = ps.executeQuery();

            Supplier supplier = new Supplier();
            if (rs.next()) {
                supplier.setId(rs.getInt("id"));
                supplier.setFullname(rs.getString("fullname"));
                supplier.setCpf(rs.getString("cnpj"));
                supplier.setEmail(rs.getString("email"));
                supplier.setPhone(rs.getString("phone"));
                supplier.setCep(rs.getString("cep"));
                supplier.setAddress(rs.getString("address"));
                supplier.setHouseNumber(rs.getInt("houseNumber"));
                supplier.setHood(rs.getString("hood"));
                supplier.setCity(rs.getString("city"));
                supplier.setState(rs.getString("state"));
            }
            return supplier;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar o fornecedor informado: " + e.getMessage());
        }
        return null;
    }

    public List<Supplier> ListSupplier() {
        List<Supplier> list = new ArrayList<>();

        try {
            String query = "SELECT * FROM Supplier";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Supplier supplier = new Supplier();

                supplier.setId(rs.getInt("id"));
                supplier.setFullname(rs.getString("fullname"));
                supplier.setCnpj(rs.getString("cnpj"));
                supplier.setEmail(rs.getString("email"));
                supplier.setPhone(rs.getString("phone"));
                supplier.setCep(rs.getString("cep"));
                supplier.setAddress(rs.getString("address"));
                supplier.setHouseNumber(rs.getInt("houseNumber"));
                supplier.setHood(rs.getString("hood"));
                supplier.setCity(rs.getString("city"));
                supplier.setState(rs.getString("state"));

                list.add(supplier);
            }
            return list;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar os fornecedores: " + e.getMessage());
        }
        return null;
    }

    public List<Supplier> FilterSupplier(String fullname) {
        List<Supplier> list = new ArrayList<>();

        try {
            String query = "SELECT * FROM Supplier WHERE fullname LIKE ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, fullname);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Supplier supplier = new Supplier();

                supplier.setId(rs.getInt("id"));
                supplier.setFullname(rs.getString("fullname"));
                supplier.setCnpj(rs.getString("cnpj"));
                supplier.setEmail(rs.getString("email"));
                supplier.setPhone(rs.getString("phone"));
                supplier.setCep(rs.getString("cep"));
                supplier.setAddress(rs.getString("address"));
                supplier.setHouseNumber(rs.getInt("houseNumber"));
                supplier.setHood(rs.getString("hood"));
                supplier.setCity(rs.getString("city"));
                supplier.setState(rs.getString("state"));

                list.add(supplier);
            }
            return list;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar os fornecedores: " + e.getMessage());
        }
        return null;
    }

    public void EditSupplier(Supplier supplier) {
        try {
            // create sql query
            String query = "UPDATE Supplier SET fullname = ?, cnpj = ?, email = ?, phone = ?, cep = ?, address = ?, "
                    + "houseNumber = ?, hood = ?, city = ?, state = ? WHERE id = ?";

            // prepare connection with DB 
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, supplier.getFullname());
            ps.setString(2, supplier.getCnpj());
            ps.setString(3, supplier.getEmail());
            ps.setString(4, supplier.getPhone());
            ps.setString(5, supplier.getCep());
            ps.setString(6, supplier.getAddress());
            ps.setInt(7, supplier.getHouseNumber());
            ps.setString(8, supplier.getHood());
            ps.setString(9, supplier.getCity());
            ps.setString(10, supplier.getState());
            ps.setInt(11, supplier.getId());

            // execute sql query
            ps.execute();

            // close connection to DB
            ps.close();

            JOptionPane.showMessageDialog(null, "Alteração realizada com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar dados do fornecedor: " + e.getMessage());
        }
    }

    public void DeleteSupplier(Supplier supplier) {
        try {
            String query = "DELETE FROM Supplier WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, supplier.getId());
            ps.execute();
            ps.close();

            JOptionPane.showMessageDialog(null, "Fornecedor deletado com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao deletar o fornecedor: " + e.getMessage());
        }
    }
}
