package com.mycompany.imobiliaria;
public class Imobiliaria {

    public static void main(String[] args) {
        RecemConstruidos RC = new RecemConstruidos(
            "Rua das Flores, 123", 200000,30000 );

        DesgasteImoveis US = new DesgasteImoveis (
            "Av. Central, 456", 200000, 25000);
    
        //O main deu muito trabalho não estava aceitando meus atributos 
    
       System.out.println("Imovel novo");
        RC.imprimirDados();

        System.out.println("Imovel usado");
        US.imprimirDados();

    }
}    

