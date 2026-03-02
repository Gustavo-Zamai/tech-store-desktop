package com.sistema.gestao.loja.bs.DAO;

import com.sistema.gestao.loja.bs.connection.Connections;
import com.sistema.gestao.loja.bs.model.Category;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class CategoryDAO {

    private Connection conn;

    // Constructor to connect into DB
    public CategoryDAO() {
        this.conn = new Connections().getConnection();
    }

    // insert method
    public void SaveCategory(Category category) {
        try {
            // create sql query
            String query = "INSERT INTO Category (categoryDescription) "
                    + "VALUES (?)";

            // prepare connection with DB 
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, category.getDescription());

            // execute sql query
            ps.execute();

            // close connection to DB
            ps.close();

            JOptionPane.showMessageDialog(null, "Categoria adicionada com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar a categoria: " + e.getMessage());
        }
    }

    // get a customer by name
    public Category GetCategory(String description) {
        try {
            // create sql query
            String query = "SELECT * FROM Category WHERE categoryDescription = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, description);
            ResultSet rs = ps.executeQuery();

            Category category = new Category();
            if (rs.next()) {
                category.setId(rs.getInt("id"));
                category.setDescription(rs.getString("categoryDescription"));
            }
            return category;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar a categoria informada: " + e.getMessage());
        }
        return null;
    }

    public List<Category> ListCategory() {
        List<Category> list = new ArrayList<>();

        try {
            String query = "SELECT * FROM Category";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Category category = new Category();

                category.setId(rs.getInt("id"));
                category.setDescription(rs.getString("categoryDescription"));

                list.add(category);
            }
            return list;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar as categorias: " + e.getMessage());
        }
        return null;
    }

    public List<Category> FilterCategory(String fullname) {
        List<Category> list = new ArrayList<>();

        try {
            String query = "SELECT * FROM Category WHERE categoryDescription LIKE ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, fullname);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Category category = new Category();

                category.setId(rs.getInt("id"));
                category.setDescription(rs.getString("categoryDescription"));;

                list.add(category);
            }
            return list;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consulta as categorias: " + e.getMessage());
        }
        return null;
    }

    public void EditCategory(Category category) {
        try {
            // create sql query
            String query = "UPDATE Category SET categoryDescription = ? WHERE id = ?";

            // prepare connection with DB 
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, category.getDescription());
            ps.setInt(2, category.getId());

            // execute sql query
            ps.execute();

            // close connection to DB
            ps.close();

            JOptionPane.showMessageDialog(null, "Alteração realizada com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar dados da categoria: " + e.getMessage());
        }
    }

    public void DeleteCategory(Category category) {
        try {
            String query = "DELETE FROM Category WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, category.getId());
            ps.execute();
            ps.close();

            JOptionPane.showMessageDialog(null, "Categoria deletada com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao deletar a categoria: " + e.getMessage());
        }
    }
}
