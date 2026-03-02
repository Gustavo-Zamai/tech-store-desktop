package com.sistema.gestao.loja.bs.DAO;

import com.sistema.gestao.loja.bs.connection.Connections;
import com.sistema.gestao.loja.bs.model.Product;
import com.sistema.gestao.loja.bs.model.Sale;
import com.sistema.gestao.loja.bs.model.SaleItem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class SaleItemDAO {

    private Connection conn;

    public SaleItemDAO() {
        this.conn = new Connections().getConnection();
    }

    public void save(SaleItem saleItem) {
        try {
            String query = "INSERT INTO saleItem (idSale, idProduct, quantity, total) VALUES (?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setInt(1, saleItem.getSale().getId());
            ps.setInt(2, saleItem.getProduct().getId());
            ps.setInt(3, saleItem.getQuantity());
            ps.setDouble(4, saleItem.getTotal());
            ps.execute();
            ps.close();

            //JOptionPane.showMessageDialog(null, "Venda realizada com sucesso");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Ocorreu algum problema ao realizar a venda: \n" + e);
        }
    }
    
    public List<SaleItem> saleItemList (int idSale) {
        try {
            List<SaleItem>list = new ArrayList<>();
            String query = "SELECT p.id, p.productName, si.quantity, s.paymentMethod, p.price, si.total "
                    + "FROM saleitem AS si "
                    + "INNER JOIN product AS p "
                    + "ON (si.idProduct = p.id) "
                    + "INNER JOIN sale AS s "
                    + "ON (si.idSale = s.id) "
                    + "WHERE si.idSale = ?";
            
            PreparedStatement ps = conn.prepareStatement(query);
            
            ps.setInt(1, idSale);
            
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                SaleItem itens = new SaleItem();
                Product product = new Product();
                Sale sale = new Sale();
                
                product.setId(rs.getInt("p.id"));
                itens.setProduct(product);
                product.setName(rs.getString("p.productName"));
                itens.setProduct(product);
                itens.setQuantity(rs.getInt("si.quantity"));
                sale.setPaymentMethod(rs.getString("s.paymentMethod"));
                itens.setSale(sale);
                product.setPrice(rs.getDouble("p.price"));
                itens.setProduct(product);
                itens.setTotal(rs.getInt("si.total"));
                
                list.add(itens);
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao gerar a lista de Itens Vendidos!" + e);
        }
    }
}
