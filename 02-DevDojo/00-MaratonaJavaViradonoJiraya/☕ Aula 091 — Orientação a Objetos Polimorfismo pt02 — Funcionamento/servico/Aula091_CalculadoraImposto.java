package servico;

import dominio.Aula091_Computador;
import dominio.Aula091_Tomate;

public class Aula091_CalculadoraImposto {
    public static void calcularImpostoComputador(Aula091_Computador computador){
        System.out.println("Relatorio de imposto do Computador");
        double imposto = computador.calcularImposto();
        System.out.println("Computador: "+ computador.getNome());
        System.out.println("Valor: "+ computador.getValor());
        System.out.println("Imposto a ser pago: "+ imposto);
    }
    public static void calcularImpostoTomate(Aula091_Tomate tomate){
        System.out.println("Relatorio de imposto do Tomate");
        double imposto = tomate.calcularImposto();
        System.out.println("Tomate: "+ tomate.getNome());
        System.out.println("Valor: "+ tomate.getValor());
        System.out.println("Imposto a ser pago: "+ imposto);
    }
}
