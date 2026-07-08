/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistema.gestao.loja.bs.api.service;

import com.sistema.gestao.loja.bs.api.ApiClient;
import com.sistema.gestao.loja.bs.api.ApiException;
import com.sistema.gestao.loja.bs.api.dto.FuncionarioRequest;
import com.sistema.gestao.loja.bs.api.dto.FuncionarioResponse;
import com.sistema.gestao.loja.bs.api.dto.LoginRequest;
import com.sistema.gestao.loja.bs.api.dto.LoginResponse;
import com.sistema.gestao.loja.bs.model.Employee;
import com.sistema.gestao.loja.bs.view.HomePage;
import com.sistema.gestao.loja.bs.view.LoginPage;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author gusta
 */
public class FuncionarioApiService {
    private static final String PATH = "/api/funcionarios";
    // O login é tratado pelo AuthController da API, que fica em /api/auth/login,
    // e não em /api/funcionarios/login (esse endpoint não existe).
    private static final String LOGIN_PATH = "/api/auth/login";

    // ---------- criar ----------
    public Employee SaveEmployee(Employee employee) {
        try {
            FuncionarioRequest request = toRequest(employee);
            FuncionarioResponse response = ApiClient.post(PATH, request, FuncionarioResponse.class);
            JOptionPane.showMessageDialog(null, "Funcionário cadastrado com sucesso!");
            return response.toEmployee();
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar funcionário: " + e.getMessage());
            return null;
        }
    }

    // ---------- buscar por nome ----------
    // Devolve um Employee "vazio" (não null) se não achar, para o chamador
    // checar getFullname() != null sem tomar NullPointerException.
    public Employee GetEmployee(String fullname) {
        try {
            FuncionarioResponse[] arr = ApiClient.get(PATH, FuncionarioResponse[].class);
            if (arr != null) {
                for (FuncionarioResponse r : arr) {
                    if (fullname.equals(r.getNomeCompleto())) {
                        return r.toEmployee();
                    }
                }
            }
            return new Employee();
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar o funcionário informado: " + e.getMessage());
            return null;
        }
    }

    // ---------- listar todos ----------
    public List<Employee> ListEmployee() {
        try {
            FuncionarioResponse[] arr = ApiClient.get(PATH, FuncionarioResponse[].class);
            return toEmployeeList(arr);
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar os funcionários: " + e.getMessage());
            return null;
        }
    }

    // ---------- filtrar por nome ----------
    public List<Employee> FilterEmployee(String fullname) {
        try {
            FuncionarioResponse[] arr = ApiClient.get(PATH, FuncionarioResponse[].class);
            List<Employee> list = new ArrayList<>();
            if (arr != null) {
                String search = fullname.toLowerCase().replace("%", "");
                for (FuncionarioResponse r : arr) {
                    if (r.getNomeCompleto().toLowerCase().contains(search)) {
                        list.add(r.toEmployee());
                    }
                }
            }
            return list;
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar os funcionários: " + e.getMessage());
            return null;
        }
    }

    // ---------- editar ----------
    public void EditEmployee(Employee employee) {
        try {
            FuncionarioRequest request = toRequest(employee);
            ApiClient.put(PATH + "/" + employee.getId(), request, FuncionarioResponse.class);
            JOptionPane.showMessageDialog(null, "Alteração realizada com sucesso!");
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar dados do funcionário: " + e.getMessage());
        }
    }

    // ---------- deletar ----------
    public void DeleteEmployee(Employee employee) {
        try {
            ApiClient.delete(PATH + "/" + employee.getId());
            JOptionPane.showMessageDialog(null, "Funcionário deletado com sucesso!");
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao deletar o funcionário: " + e.getMessage());
        }
    }

    // ---------- login ----------
    public void login(String email, String senha) {
        try {
            LoginRequest loginRequest = new LoginRequest();
            loginRequest.setEmail(email);
            loginRequest.setSenha(senha);

            LoginResponse response = ApiClient.post(LOGIN_PATH, loginRequest, LoginResponse.class);

            if (response != null) {
                HomePage homePage = new HomePage();
                homePage.loggedUser = response.getNome();
                homePage.position = response.getCargo();

                // Busca o nível de acesso completo
                FuncionarioResponse funcResponse = ApiClient.get(PATH + "/" + response.getId(), FuncionarioResponse.class);
                homePage.accessLevel = funcResponse.getNivelAcesso();

                if ("admin".equals(homePage.accessLevel)) {
                    JOptionPane.showMessageDialog(null, "Seja Bem-Vindo ao Sistema, " + homePage.loggedUser);
                    homePage.setVisible(true);
                } else {
                    homePage.employeeList.setVisible(false);
                    homePage.productMenu.setEnabled(false);
                    JOptionPane.showMessageDialog(null, "Seja Bem-Vindo ao Sistema, " + homePage.loggedUser);
                    homePage.setVisible(true);
                }
            }

        } catch (ApiException e) {
            LoginPage loginPage = new LoginPage();
            JOptionPane.showMessageDialog(null, "Dados inválidos! \n Tente Novamente");
            loginPage.setVisible(true);
        }
    }

    // ---------- helpers ----------

    private List<Employee> toEmployeeList(FuncionarioResponse[] arr) {
        List<Employee> list = new ArrayList<>();
        if (arr != null) {
            for (FuncionarioResponse r : arr) {
                list.add(r.toEmployee());
            }
        }
        return list;
    }

    private FuncionarioRequest toRequest(Employee employee) {
        FuncionarioRequest request = new FuncionarioRequest();
        request.setNomeCompleto(employee.getFullname());
        request.setCpf(employee.getCpf());
        request.setEmail(employee.getEmail());
        request.setSenha(employee.getPasswd());
        request.setCargo(employee.getPosition());
        request.setNivelAcesso(employee.getAccessLevel());
        request.setTelefone(employee.getPhone());
        request.setCep(employee.getCep());
        request.setEndereco(employee.getAddress());
        request.setNumero(employee.getHouseNumber());
        request.setBairro(employee.getHood());
        request.setCidade(employee.getCity());
        request.setEstado(employee.getState());
        request.setIdEmpresa(employee.getCompany() != null ? employee.getCompany().getId() : null);
        request.setDataContratacao(LocalDateTime.now());
        request.setAtivo(true);
        return request;
    }
}
