package com.sistema.gestao.loja.bs.DAO;

import com.sistema.gestao.loja.bs.connection.Connections;
import com.sistema.gestao.loja.bs.model.Employee;
import com.sistema.gestao.loja.bs.view.HomePage;
import com.sistema.gestao.loja.bs.view.LoginPage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class EmployeeDAO {
    private Connection conn;

    // Constructor to connect into DB
    public EmployeeDAO() {
        this.conn = new Connections().getConnection();
    }

    // insert method
    public void SaveEmployee(Employee employee) {
        try {
            // create sql query
            String query = "INSERT INTO Employee (fullname, cpf, email, passwd, position, accessLevel,"
                    + " phone, cep, address, houseNumber, hood, city, state) "
                    + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";

            // prepare connection with DB 
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, employee.getFullname());
            ps.setString(2, employee.getCpf());
            ps.setString(3, employee.getEmail());
            ps.setString(4, employee.getPasswd());
            ps.setString(5, employee.getPosition());
            ps.setString(6, employee.getAccessLevel());
            ps.setString(7, employee.getPhone());
            ps.setString(8, employee.getCep());
            ps.setString(9, employee.getAddress());
            ps.setInt(10, employee.getHouseNumber());
            ps.setString(11, employee.getHood());
            ps.setString(12, employee.getCity());
            ps.setString(13, employee.getState());

            // execute sql query
            ps.execute();

            // close connection to DB
            ps.close();

            JOptionPane.showMessageDialog(null, "Funcionário cadastrado com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar funcionário: " + e.getMessage());
        }
    }

    // get a customer by name
    public Employee GetEmployee(String fullname) {
        try {
            // create sql query
            String query = "SELECT * FROM Employee WHERE fullname = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, fullname);
            ResultSet rs = ps.executeQuery();

            Employee employee = new Employee();
            if (rs.next()) {
                employee.setId(rs.getInt("id"));
                employee.setFullname(rs.getString("fullname"));
                employee.setCpf(rs.getString("cpf"));
                employee.setEmail(rs.getString("email"));
                employee.setPasswd(rs.getString("passwd"));
                employee.setPosition(rs.getString("position"));
                employee.setAccessLevel(rs.getString("accessLevel"));
                employee.setPhone(rs.getString("phone"));
                employee.setCep(rs.getString("cep"));
                employee.setAddress(rs.getString("address"));
                employee.setHouseNumber(rs.getInt("houseNumber"));
                employee.setHood(rs.getString("hood"));
                employee.setCity(rs.getString("city"));
                employee.setState(rs.getString("state"));
            }
            return employee;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar o funcionário informado: " + e.getMessage());
        }
        return null;
    }

    public List<Employee> ListEmployee() {
        List<Employee> list = new ArrayList<>();

        try {
            String query = "SELECT * FROM Employee";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Employee employee = new Employee();

                employee.setId(rs.getInt("id"));
                employee.setFullname(rs.getString("fullname"));
                employee.setCpf(rs.getString("cpf"));
                employee.setEmail(rs.getString("email"));
                employee.setPasswd(rs.getString("passwd"));
                employee.setPosition(rs.getString("position"));
                employee.setAccessLevel(rs.getString("accessLevel"));
                employee.setPhone(rs.getString("phone"));
                employee.setCep(rs.getString("cep"));
                employee.setAddress(rs.getString("address"));
                employee.setHouseNumber(rs.getInt("houseNumber"));
                employee.setHood(rs.getString("hood"));
                employee.setCity(rs.getString("city"));
                employee.setState(rs.getString("state"));

                list.add(employee);
            }
            return list;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar os funcionários: " + e.getMessage());
        }
        return null;
    }

    public List<Employee> FilterEmployee(String fullname) {
        List<Employee> list = new ArrayList<>();

        try {
            String query = "SELECT * FROM Employee WHERE fullname LIKE ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, fullname);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Employee employee = new Employee();

                employee.setId(rs.getInt("id"));
                employee.setFullname(rs.getString("fullname"));
                employee.setCpf(rs.getString("cpf"));
                employee.setEmail(rs.getString("email"));
                employee.setPasswd(rs.getString("passwd"));
                employee.setPosition(rs.getString("position"));
                employee.setAccessLevel(rs.getString("accessLevel"));
                employee.setPhone(rs.getString("phone"));
                employee.setCep(rs.getString("cep"));
                employee.setAddress(rs.getString("address"));
                employee.setHouseNumber(rs.getInt("houseNumber"));
                employee.setHood(rs.getString("hood"));
                employee.setCity(rs.getString("city"));
                employee.setState(rs.getString("state"));

                list.add(employee);
            }
            return list;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar os funcionários: " + e.getMessage());
        }
        return null;
    }

    public void EditEmployee(Employee employee) {
        try {
            // create sql query
            String query = "UPDATE Employee SET fullname = ?, cpf = ?, email = ?, passwd = ?, position = ?, "
                    + "accessLevel = ?, phone = ?, cep = ?, address = ?, "
                    + "houseNumber = ?, hood = ?, city = ?, state = ? WHERE id = ?";

            // prepare connection with DB 
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, employee.getFullname());
            ps.setString(2, employee.getCpf());
            ps.setString(3, employee.getEmail());
            ps.setString(4, employee.getPasswd());
            ps.setString(5, employee.getPosition());
            ps.setString(6, employee.getAccessLevel());
            ps.setString(7, employee.getPhone());
            ps.setString(8, employee.getCep());
            ps.setString(9, employee.getAddress());
            ps.setInt(10, employee.getHouseNumber());
            ps.setString(11, employee.getHood());
            ps.setString(12, employee.getCity());
            ps.setString(13, employee.getState());
            ps.setInt(14, employee.getId());

            // execute sql query
            ps.execute();

            // close connection to DB
            ps.close();

            JOptionPane.showMessageDialog(null, "Alteração realizada com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar dados do funcionário: " + e.getMessage());
        }
    }

    public void DeleteEmployee(Employee employee) {
        try {
            String query = "DELETE FROM Employee WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, employee.getId());
            ps.execute();
            ps.close();

            JOptionPane.showMessageDialog(null, "Funcionário deletado com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao deletar o funcionário: " + e.getMessage());
        }
    }
    
    public void login(String email, String passwd) {
        try {
            String query = "SELECT * FROM Employee WHERE BINARY email = TRIM(?) AND passwd = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, email);
            ps.setString(2, passwd);
            
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                if(rs.getString("accessLevel").equals("Admin")){
                HomePage homePage = new HomePage();
                homePage.loggedUser = rs.getString("fullname");
                homePage.position = rs.getString("position");
                homePage.accessLevel = rs.getString("accessLevel");
                JOptionPane.showMessageDialog(null, "Seja Bem-Vindo ao Sistema, " + homePage.loggedUser);
                homePage.setVisible(true);   
                }else if(rs.getString("accessLevel").equals("User")){
                HomePage homePage = new HomePage();
                homePage.loggedUser = rs.getString("fullname");
                homePage.position = rs.getString("position");
                homePage.accessLevel = rs.getString("accessLevel");
                homePage.employeeList.setVisible(false);
                homePage.productMenu.setEnabled(false);
                JOptionPane.showMessageDialog(null, "Seja Bem-Vindo ao Sistema, " + homePage.loggedUser);
                homePage.setVisible(true);   
                }
                
            } else {
                LoginPage loginPage = new LoginPage();
                JOptionPane.showMessageDialog(null, "Dados inválidos! \n Tente Novamente");
                loginPage.setVisible(true);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Ocorreu um erro: " + e.getMessage());
        }
    }
}
