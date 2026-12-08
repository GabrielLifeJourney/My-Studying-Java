package servico;

import dominio.Aula092_Computador;
import dominio.Aula092_Produto;
import dominio.Aula092_Tomate;

public class Aula092_CalculadoraImposto {

    public static void calcularImposto(Aula092_Produto produto){
        System.out.println("Relatorio de Imposto");
        double imposto = produto.calcularImposto();
        System.out.println("Produto: "+produto.getNome());
        System.out.println("Preço: "+produto.getValor());
        System.out.println("Imposto a ser pago: "+imposto);

    }
}
