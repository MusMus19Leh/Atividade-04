package com.mycompany.imobiliaria;
public class RecemConstruidos extends Imoveis {
    public double valorAdicional;

    public RecemConstruidos(String endereco, int par, int vendas) {
        super(endereco, vendas);
        this.valorAdicional = valorAdicional;
    }

    public double getVendas() {
        return vendas + valorAdicional;
    }
    
    public void imprimirDados(){
        System.out.println("Enedereço:" + this.valorAdicional);
        System.out.println("Valor final: R$" + this.getVendas());
    }
  
}
