package com.sistema.gestao.loja.bs.model;

public class Supplier extends Customer {


    private String cnpj;

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    @Override
    public String toString() {
        return this.getFullname();
    }
}
