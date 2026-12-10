package test;

import dominio.Aula093_Computador;
import dominio.Aula093_Produto;
import dominio.Aula093_Tomate;
import servico.Aula093_CalculadoraImposto;

public class Aula093_ProdutoTest03 {
    public static void main(String[] args) {
        Aula093_Produto produto = new Aula093_Computador("Ryzen 9",3000);
        Aula093_Tomate tomate = new Aula093_Tomate("Americano",12);
        tomate.setDataValidade("11/12/2021");

        Aula093_CalculadoraImposto.calcularImposto(tomate);
        Aula093_CalculadoraImposto.calcularImposto(produto);

    }
}
