package test;

import dominio.Aula090_Computador;
import dominio.Aula090_Tomate;
import servico.Aula090_CalculadoraImposto;

public class Aula090_ProdutoTest01 {
    public static void main(String[] args) {
        Aula090_Computador computador = new Aula090_Computador("Macbook Pro 14 Polegadas M6",25000);
        Aula090_Tomate tomate = new Aula090_Tomate("Tomate Italiano", 16);

        System.out.println("\n++++++++++++++++++++\n");
        Aula090_CalculadoraImposto.calcularImpostoComputador(computador);
        System.out.println("\n++++++++++++++++++++\n");
        Aula090_CalculadoraImposto.calcularImpostoTomate(tomate);
    }
}
