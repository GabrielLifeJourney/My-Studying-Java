package test;

import dominio.Aula092_Computador;
import dominio.Aula092_Produto;
import dominio.Aula092_Tomate;

public class Aula092_ProdutoTest02 {
    public static void main(String[] args) {
        Aula092_Produto produto = new Aula092_Computador("Ryzen 9",3000);
        System.out.println(produto.getNome());
        System.out.println(produto.getValor());
        System.out.println(produto.calcularImposto());
        System.out.println("\n++++++++++++++\n");
        Aula092_Produto produto2 = new Aula092_Tomate("Americano",20);
        System.out.println(produto2.getNome());
        System.out.println(produto2.getValor());
        System.out.println(produto2.calcularImposto());
    }
}
