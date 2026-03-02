package com.sistema.gestao.loja.bs.DAO;

import com.sistema.gestao.loja.bs.connection.Connections;
import com.sistema.gestao.loja.bs.model.Customer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class CustomerDAO {

    private Connection conn;

    // Constructor to connect into DB
    public CustomerDAO() {
        this.conn = new Connections().getConnection();
    }

    // insert method
    public void SaveCustomer(Customer customer) {
        try {
            // create sql query
            String query = "INSERT INTO Customer (fullname, cpf, email, phone, cep, address, houseNumber, hood, city, state) "
                    + "VALUES (?,?,?,?,?,?,?,?,?,?)";

            // prepare connection with DB 
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, customer.getFullname());
            ps.setString(2, customer.getCpf());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getPhone());
            ps.setString(5, customer.getCep());
            ps.setString(6, customer.getAddress());
            ps.setInt(7, customer.getHouseNumber());
            ps.setString(8, customer.getHood());
            ps.setString(9, customer.getCity());
            ps.setString(10, customer.getState());

            // execute sql query
            ps.execute();

            // close connection to DB
            ps.close();

            JOptionPane.showMessageDialog(null, "Cliente foi adicionado com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar cliente: " + e.getMessage());
        }
    }

    // get a customer by name
    public Customer GetCustomer(String fullname) {
        try {
            // create sql query
            String query = "SELECT * FROM Customer WHERE fullname = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, fullname);
            ResultSet rs = ps.executeQuery();

            Customer customer = new Customer();
            if (rs.next()) {
                customer.setId(rs.getInt("id"));
                customer.setFullname(rs.getString("fullname"));
                customer.setCpf(rs.getString("cpf"));
                customer.setEmail(rs.getString("email"));
                customer.setPhone(rs.getString("phone"));
                customer.setCep(rs.getString("cep"));
                customer.setAddress(rs.getString("address"));
                customer.setHouseNumber(rs.getInt("houseNumber"));
                customer.setHood(rs.getString("hood"));
                customer.setCity(rs.getString("city"));
                customer.setState(rs.getString("state"));
            }
            return customer;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar cliente informado: " + e.getMessage());
        }
        return null;
    }
    
     public Customer GetCustomerByCpf(String cpf) {
        try {
            // create sql query
            String query = "SELECT * FROM Customer WHERE cpf = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, cpf);
            ResultSet rs = ps.executeQuery();

            Customer customer = new Customer();
            if (rs.next()) {
                customer.setId(rs.getInt("id"));
                customer.setFullname(rs.getString("fullname"));
                customer.setCpf(rs.getString("cpf"));
                customer.setEmail(rs.getString("email"));
                customer.setPhone(rs.getString("phone"));
                customer.setCep(rs.getString("cep"));
                customer.setAddress(rs.getString("address"));
                customer.setHouseNumber(rs.getInt("houseNumber"));
                customer.setHood(rs.getString("hood"));
                customer.setCity(rs.getString("city"));
                customer.setState(rs.getString("state"));
            }
            return customer;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar cliente informado: " + e.getMessage());
        }
        return null;
    }

    public List<Customer> ListCustomers() {
        List<Customer> list = new ArrayList<>();

        try {
            String query = "SELECT * FROM Customer";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Customer customer = new Customer();

                customer.setId(rs.getInt("id"));
                customer.setFullname(rs.getString("fullname"));
                customer.setCpf(rs.getString("cpf"));
                customer.setEmail(rs.getString("email"));
                customer.setPhone(rs.getString("phone"));
                customer.setCep(rs.getString("cep"));
                customer.setAddress(rs.getString("address"));
                customer.setHouseNumber(rs.getInt("houseNumber"));
                customer.setHood(rs.getString("hood"));
                customer.setCity(rs.getString("city"));
                customer.setState(rs.getString("state"));

                list.add(customer);
            }
            return list;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consulta os clientes: " + e.getMessage());
        }
        return null;
    }

    public List<Customer> FilterCustomers(String fullname) {
        List<Customer> list = new ArrayList<>();

        try {
            String query = "SELECT * FROM Customer WHERE fullname LIKE ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, fullname);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Customer customer = new Customer();

                customer.setId(rs.getInt("id"));
                customer.setFullname(rs.getString("fullname"));
                customer.setCpf(rs.getString("cpf"));
                customer.setEmail(rs.getString("email"));
                customer.setPhone(rs.getString("phone"));
                customer.setCep(rs.getString("cep"));
                customer.setAddress(rs.getString("address"));
                customer.setHouseNumber(rs.getInt("houseNumber"));
                customer.setHood(rs.getString("hood"));
                customer.setCity(rs.getString("city"));
                customer.setState(rs.getString("state"));

                list.add(customer);
            }
            return list;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consulta os clientes: " + e.getMessage());
        }
        return null;
    }

    public List<Customer> FilterCustomersByCpf(String cpf) {
        List<Customer> list = new ArrayList<>();

        try {
            String query = "SELECT * FROM Customer WHERE cpf LIKE ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, cpf);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Customer customer = new Customer();

                customer.setId(rs.getInt("id"));
                customer.setFullname(rs.getString("fullname"));
                customer.setCpf(rs.getString("cpf"));
                customer.setEmail(rs.getString("email"));
                customer.setPhone(rs.getString("phone"));
                customer.setCep(rs.getString("cep"));
                customer.setAddress(rs.getString("address"));
                customer.setHouseNumber(rs.getInt("houseNumber"));
                customer.setHood(rs.getString("hood"));
                customer.setCity(rs.getString("city"));
                customer.setState(rs.getString("state"));

                list.add(customer);
            }
            return list;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consulta os clientes: " + e.getMessage());
        }
        return null;
    }

    public void EditCustomer(Customer customer) {
        try {
            // create sql query
            String query = "UPDATE Customer SET fullname = ?, cpf = ?, email = ?, phone = ?, cep = ?, address = ?, "
                    + "houseNumber = ?, hood = ?, city = ?, state = ? WHERE id = ?";

            // prepare connection with DB 
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, customer.getFullname());
            ps.setString(2, customer.getCpf());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getPhone());
            ps.setString(5, customer.getCep());
            ps.setString(6, customer.getAddress());
            ps.setInt(7, customer.getHouseNumber());
            ps.setString(8, customer.getHood());
            ps.setString(9, customer.getCity());
            ps.setString(10, customer.getState());
            ps.setInt(11, customer.getId());

            // execute sql query
            ps.execute();

            // close connection to DB
            ps.close();

            JOptionPane.showMessageDialog(null, "Alteração realizada com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar dados do cliente: " + e.getMessage());
        }
    }

    public void DeleteCustomer(Customer customer) {
        try {
            String query = "DELETE FROM Customer WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, customer.getId());
            ps.execute();
            ps.close();

            JOptionPane.showMessageDialog(null, "Cliente deletado com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao deletar o cliente: " + e.getMessage());
        }
    }
}
