/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistema.gestao.loja.bs.api.service;

import com.sistema.gestao.loja.bs.api.ApiClient;
import com.sistema.gestao.loja.bs.api.ApiException;
import com.sistema.gestao.loja.bs.api.dto.ClienteRequest;
import com.sistema.gestao.loja.bs.api.dto.ClienteResponse;
import com.sistema.gestao.loja.bs.model.Customer;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author gusta
 */
public class ClienteApiService {
    private static final String PATH = "/api/clientes";

    // ---------- criar ----------
    public Customer SaveCustomer(Customer customer) {
        try {
            ClienteRequest request = toRequest(customer);
            ClienteResponse response = ApiClient.post(PATH, request, ClienteResponse.class);
            JOptionPane.showMessageDialog(null, "Cliente foi adicionado com sucesso!");
            return response.toCustomer();
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar cliente: " + e.getMessage());
            return null;
        }
    }

    // ---------- buscar por nome ----------
    // Devolve um Customer "vazio" (não null) se não achar, para o chamador
    // checar getFullname() != null sem tomar NullPointerException.
    public Customer GetCustomer(String fullname) {
        try {
            ClienteResponse[] arr = ApiClient.get(PATH, ClienteResponse[].class);
            if (arr != null) {
                for (ClienteResponse r : arr) {
                    if (fullname.equals(r.getNomeCompleto())) {
                        return r.toCustomer();
                    }
                }
            }
            return new Customer();
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar cliente informado: " + e.getMessage());
            return null;
        }
    }

    // ---------- buscar por CPF ----------
    // Mesmo raciocínio: devolve Customer "vazio" (não null) se não achar.
    public Customer GetCustomerByCpf(String cpf) {
        try {
            ClienteResponse[] arr = ApiClient.get(PATH, ClienteResponse[].class);
            if (arr != null) {
                for (ClienteResponse r : arr) {
                    if (cpf.equals(r.getCpf())) {
                        return r.toCustomer();
                    }
                }
            }
            return new Customer();
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar cliente informado: " + e.getMessage());
            return null;
        }
    }

    // ---------- listar todos ----------
    public List<Customer> ListCustomers() {
        try {
            ClienteResponse[] arr = ApiClient.get(PATH, ClienteResponse[].class);
            return toCustomerList(arr);
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar os clientes: " + e.getMessage());
            return null;
        }
    }

    // ---------- filtrar por nome ----------
    public List<Customer> FilterCustomers(String fullname) {
        try {
            ClienteResponse[] arr = ApiClient.get(PATH, ClienteResponse[].class);
            List<Customer> list = new ArrayList<>();
            if (arr != null) {
                String search = fullname.toLowerCase().replace("%", "");
                for (ClienteResponse r : arr) {
                    if (r.getNomeCompleto().toLowerCase().contains(search)) {
                        list.add(r.toCustomer());
                    }
                }
            }
            return list;
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar os clientes: " + e.getMessage());
            return null;
        }
    }

    // ---------- filtrar por CPF ----------
    public List<Customer> FilterCustomersByCpf(String cpf) {
        try {
            ClienteResponse[] arr = ApiClient.get(PATH, ClienteResponse[].class);
            List<Customer> list = new ArrayList<>();
            if (arr != null) {
                String search = cpf.replace("%", "");
                for (ClienteResponse r : arr) {
                    if (r.getCpf().contains(search)) {
                        list.add(r.toCustomer());
                    }
                }
            }
            return list;
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao consultar os clientes: " + e.getMessage());
            return null;
        }
    }

    // ---------- editar ----------
    public void EditCustomer(Customer customer) {
        try {
            ClienteRequest request = toRequest(customer);
            ApiClient.put(PATH + "/" + customer.getId(), request, ClienteResponse.class);
            JOptionPane.showMessageDialog(null, "Alteração realizada com sucesso!");
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar dados do cliente: " + e.getMessage());
        }
    }

    // ---------- deletar ----------
    public void DeleteCustomer(Customer customer) {
        try {
            ApiClient.delete(PATH + "/" + customer.getId());
            JOptionPane.showMessageDialog(null, "Cliente deletado com sucesso!");
        } catch (ApiException e) {
            JOptionPane.showMessageDialog(null, "Erro ao deletar o cliente: " + e.getMessage());
        }
    }

    // ---------- helpers ----------

    private List<Customer> toCustomerList(ClienteResponse[] arr) {
        List<Customer> list = new ArrayList<>();
        if (arr != null) {
            for (ClienteResponse r : arr) {
                list.add(r.toCustomer());
            }
        }
        return list;
    }

    private ClienteRequest toRequest(Customer customer) {
        ClienteRequest request = new ClienteRequest();
        request.setNomeCompleto(customer.getFullname());
        request.setCpf(customer.getCpf());
        request.setEmail(customer.getEmail());
        request.setTelefone(customer.getPhone());
        request.setCep(customer.getCep());
        request.setEndereco(customer.getAddress());
        request.setNumero(customer.getHouseNumber());
        request.setBairro(customer.getHood());
        request.setCidade(customer.getCity());
        request.setEstado(customer.getState());
        request.setDataCadastro(LocalDateTime.now());
        request.setAtivo(true);
        request.setIndicadorIe(customer.getIndicatorIe());
        return request;
    }
}
