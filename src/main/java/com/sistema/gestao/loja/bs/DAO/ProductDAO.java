package com.sistema.gestao.loja.bs.DAO;

import com.sistema.gestao.loja.bs.connection.Connections;
import com.sistema.gestao.loja.bs.model.Category;
import com.sistema.gestao.loja.bs.model.Product;
import com.sistema.gestao.loja.bs.model.Supplier;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ProductDAO {

    private Connection conn;

    // Constructor to connect into DB
    public ProductDAO() {
        this.conn = new Connections().getConnection();
    }

    // insert method
    public void SaveProduct(Product product) {
        try {
            // create sql query
            String query = "INSERT INTO Product (productName, productDescription, price, amount, idSupplier, idCategory) "
                    + "VALUES (?,?,?,?,?,?)";

            // prepare connection with DB 
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, product.getName());
            ps.setString(2, product.getDescription());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getAmount());
            ps.setInt(5, product.getSupplier().getId());
            ps.setInt(6, product.getCategory().getId());

            // execute sql query
            ps.execute();

            // close connection to DB
            ps.close();

            JOptionPane.showMessageDialog(null, "Produto foi adicionado com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar o produto: " + e.getMessage());
        }
    }

    // get a customer by name
    public Product GetProduct(String productName) {
        try {
            // create sql query
            String query = "SELECT p.id, p.productName, p.productDescription, p.price, p.amount, s.fullname, c.categoryDescription"
                    + "  FROM Product AS p "
                    + "INNER JOIN Supplier AS s ON p.idSupplier = s.id "
                    + "INNER JOIN Category AS c ON p.idCategory = c.id"
                    + " WHERE p.productName = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, productName);
            ResultSet rs = ps.executeQuery();

            Product product = new Product();
            Supplier supplier = new Supplier();
            Category category = new Category();
            if (rs.next()) {
                product.setId(rs.getInt("p.id"));
                product.setName(rs.getString("p.productName"));
                product.setDescription(rs.getString("p.productDescription"));
                product.setPrice(rs.getDouble("p.price"));
                product.setAmount(rs.getInt("p.amount"));
                supplier.setFullname(rs.getString("s.fullname"));
                category.setDescription(rs.getString("c.categoryDescription"));
                product.setSupplier(supplier);
                product.setCategory(category);

            }
            return product;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar o produto informado: " + e.getMessage());
        }
        return null;
    }
    
    public Product GetProductById(int id) {
        try {
            // create sql query
            String query = "SELECT p.id, p.productName, p.productDescription, p.price, p.amount, s.fullname, c.categoryDescription"
                    + "  FROM Product AS p "
                    + "INNER JOIN Supplier AS s ON p.idSupplier = s.id "
                    + "INNER JOIN Category AS c ON p.idCategory = c.id"
                    + " WHERE p.id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            Product product = new Product();
            Supplier supplier = new Supplier();
            Category category = new Category();
            if (rs.next()) {
                product.setId(rs.getInt("p.id"));
                product.setName(rs.getString("p.productName"));
                product.setDescription(rs.getString("p.productDescription"));
                product.setPrice(rs.getDouble("p.price"));
                product.setAmount(rs.getInt("p.amount"));
                supplier.setFullname(rs.getString("s.fullname"));
                category.setDescription(rs.getString("c.categoryDescription"));
                product.setSupplier(supplier);
                product.setCategory(category);

            }
            return product;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar o produto informado: " + e.getMessage());
        }
        return null;
    }

    public List<Product> ListProduct() {
        List<Product> list = new ArrayList<>();

        try {
            String query = "SELECT p.id, p.productName, p.productDescription, p.price, p.amount,s.fullname, c.categoryDescription"
                    + " FROM Product AS p "
                    + "INNER JOIN Supplier AS s ON p.idSupplier = s.id "
                    + "INNER JOIN Category AS c ON p.idCategory = c.id";

            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product product = new Product();
                Supplier supplier = new Supplier();
                Category category = new Category();

                product.setId(rs.getInt("p.id"));
                product.setName(rs.getString("p.productName"));
                product.setDescription(rs.getString("p.productDescription"));
                product.setPrice(rs.getDouble("p.price"));
                product.setAmount(rs.getInt("p.amount"));
                supplier.setFullname(rs.getString("s.fullname"));
                category.setDescription(rs.getString("c.categoryDescription"));
                product.setSupplier(supplier);
                product.setCategory(category);

                list.add(product);
            }
            return list;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consulta os clientes: " + e.getMessage());
        }
        return null;
    }

    public List<Product> FilterProducts(String productName) {
        List<Product> list = new ArrayList<>();

        try {
            String query = "SELECT p.id, p.productName, p.productDescription, p.price, p.amount,s.fullname, c.categoryDescription"
                    + "  FROM Product AS p "
                    + "INNER JOIN Supplier AS s ON p.idSupplier = s.id "
                    + "INNER JOIN Category AS c ON p.idCategory = c.id"
                    + " WHERE p.productName LIKE ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, productName);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product product = new Product();
                Supplier supplier = new Supplier();
                Category category = new Category();

                product.setId(rs.getInt("p.id"));
                product.setName(rs.getString("p.productName"));
                product.setDescription(rs.getString("p.productDescription"));
                product.setPrice(rs.getDouble("p.price"));
                product.setAmount(rs.getInt("p.amount"));
                supplier.setFullname(rs.getString("s.fullname"));
                category.setDescription(rs.getString("c.categoryDescription"));
                product.setSupplier(supplier);
                product.setCategory(category);

                list.add(product);
            }
            return list;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consulta os clientes: " + e.getMessage());
        }
        return null;
    }

    public void EditProduct(Product product) {
        try {
            // create sql query
            String query = "UPDATE Product SET productName = ?, productDescription = ?, price = ?, amount = ?, idSupplier = ?, "
                    + "idCategory = ? WHERE id = ?";

            // prepare connection with DB 
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, product.getName());
            ps.setString(2, product.getDescription());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getAmount());
            ps.setInt(5, product.getSupplier().getId());
            ps.setInt(6, product.getCategory().getId());
            ps.setInt(7, product.getId());

            // execute sql query
            ps.execute();

            // close connection to DB
            ps.close();

            JOptionPane.showMessageDialog(null, "Alteração realizada com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao realizar atualização de produto: " + e.getMessage());
        }
    }

    public void DeleteProduct(Product product) {
        try {
            String query = "DELETE FROM Product WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, product.getId());
            ps.execute();
            ps.close();

            JOptionPane.showMessageDialog(null, "Produto deletado com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao deletar o produto: " + e.getMessage());
        }
    }
    
    public void addOnStock(int id, int newQuantity) {
        try {
            String query = "UPDATE Product SET amount = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, newQuantity);
            ps.setInt(2, id);
            ps.execute();
            ps.close();
            
            JOptionPane.showMessageDialog(null, "Estoque atualizado com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar o estoque: " + e.getMessage());
        }
    }
    
    public void removeOnStock(int newQuantity, int id) {
        try {
            String query = "UPDATE Product SET amount = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ps.setInt(2, newQuantity);
            ps.execute();
            ps.close();
            
            //JOptionPane.showMessageDialog(null, "Estoque atualizado com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar o estoque: " + e.getMessage());
        }
    }
    
    public int amountInStock(int id) {
        try {
            int currentAmount = 0;
            String query = "SELECT amount FROM Product WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()) {
                currentAmount = (rs.getInt("amount"));
            }
            return currentAmount;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao acessar a quantidade de produtos em estoque: " + e);
        }
    } 
}
