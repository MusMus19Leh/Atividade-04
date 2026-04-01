package com.mycompany.imobiliaria;
public class Imoveis {
    protected String endereco;
    protected double vendas;

    public Imoveis(String endereco, double vendas) {
        this.endereco = endereco;
        this.vendas = vendas;
    }

    public String getEndereco() {
        return endereco;
    }

    public double getVendas() {
        return vendas;
    }
    public void imprimirDados(){
        System.out.println("Enedereço:" + this.endereco);
        System.out.println("Valor base: R$" + this.vendas);
    }
    
}
