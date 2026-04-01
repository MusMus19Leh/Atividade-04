package com.mycompany.imobiliaria;
public class DesgasteImoveis extends Imoveis{
    protected double desconto;

    public DesgasteImoveis(String endereco, int par, int vendas) {
        super(endereco, vendas);
        this.desconto = desconto;
    }

    public double getDesconto() {
        return vendas - desconto;
    }
    public void imprimirDados(){
        System.out.println("Enedereço:" + this.desconto);
        System.out.println("Valor final: R$" + this.getVendas());
    }
}
