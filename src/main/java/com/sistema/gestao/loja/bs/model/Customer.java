package com.sistema.gestao.loja.bs.model;

public class Customer {

    private int id;
    private String fullname;
    private String cpf;
    private String email;
    private String phone;
    private String cep;
    private String address;
    private int houseNumber;
    private String hood;
    private String city;
    private String state;

    // Indicador de IE do destinatário (indIEDest na NFe/NFC-e):
    // 1-Contribuinte ICMS, 2-Contribuinte isento de Inscrição, 9-Não Contribuinte.
    // Conceitualmente só se aplica a Customer/Cliente (não a Employee/Supplier,
    // que também herdam desta classe), mas fica aqui para reaproveitar a
    // estrutura já existente - só é exposto na tela de Cliente.
    private Integer indicatorIe;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getHouseNumber() {
        return houseNumber;
    }

    public void setHouseNumber(int houseNumber) {
        this.houseNumber = houseNumber;
    }

    public String getHood() {
        return hood;
    }

    public void setHood(String hood) {
        this.hood = hood;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Integer getIndicatorIe() {
        return indicatorIe;
    }

    public void setIndicatorIe(Integer indicatorIe) {
        this.indicatorIe = indicatorIe;
    }
}
