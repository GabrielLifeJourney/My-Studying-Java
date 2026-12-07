package test;

import dominio.Aula091_Computador;
import dominio.Aula091_Produto;
import dominio.Aula091_Tomate;

public class Aula091_ProdutoTest02 {
    public static void main(String[] args) {
        Aula091_Produto produto = new Aula091_Computador("Ryzen 9",3000);
        System.out.println(produto.getNome());
        System.out.println(produto.getValor());
        System.out.println(produto.calcularImposto());
        System.out.println("\n++++++++++++++\n");
        Aula091_Produto produto2 = new Aula091_Tomate("Americano",20);
        System.out.println(produto2.getNome());
        System.out.println(produto2.getValor());
        System.out.println(produto2.calcularImposto());
    }
}
