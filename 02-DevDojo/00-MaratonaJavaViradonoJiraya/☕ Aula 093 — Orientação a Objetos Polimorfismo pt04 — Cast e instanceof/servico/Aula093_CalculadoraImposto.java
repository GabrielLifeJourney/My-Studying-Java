package servico;

import dominio.Aula093_Produto;
import dominio.Aula093_Tomate;

public class Aula093_CalculadoraImposto {

    public static void calcularImposto(Aula093_Produto produto){
        System.out.println("Relatorio de Imposto");
        double imposto = produto.calcularImposto();
        System.out.println("Produto: "+produto.getNome());
        System.out.println("Preço: "+produto.getValor());
        System.out.println("Imposto a ser pago: "+imposto);
        if (produto instanceof Aula093_Tomate) {
            String dataValidade = ((Aula093_Tomate) produto).getDataValidade();
            System.out.println(dataValidade);
        }

    }
}
