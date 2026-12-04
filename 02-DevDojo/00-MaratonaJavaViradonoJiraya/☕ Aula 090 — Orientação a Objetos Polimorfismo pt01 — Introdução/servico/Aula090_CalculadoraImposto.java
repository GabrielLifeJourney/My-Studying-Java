package servico;

import dominio.Aula090_Computador;
import dominio.Aula090_Tomate;

public class Aula090_CalculadoraImposto {
    public static void calcularImpostoComputador(Aula090_Computador computador){
        System.out.println("Relatorio de imposto do Computador");
        double imposto = computador.calcularImposto();
        System.out.println("Computador: "+ computador.getNome());
        System.out.println("Valor: "+ computador.getValor());
        System.out.println("Imposto a ser pago: "+ imposto);
    }
    public static void calcularImpostoTomate(Aula090_Tomate tomate){
        System.out.println("Relatorio de imposto do Tomate");
        double imposto = tomate.calcularImposto();
        System.out.println("Tomate: "+ tomate.getNome());
        System.out.println("Valor: "+ tomate.getValor());
        System.out.println("Imposto a ser pago: "+ imposto);
    }
}
