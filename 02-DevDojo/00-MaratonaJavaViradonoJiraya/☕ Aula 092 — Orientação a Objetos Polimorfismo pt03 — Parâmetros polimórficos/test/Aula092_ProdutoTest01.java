package test;

import dominio.Aula092_Computador;
import dominio.Aula092_Televisao;
import dominio.Aula092_Tomate;
import servico.Aula092_CalculadoraImposto;

public class Aula092_ProdutoTest01 {
    public static void main(String[] args) {
        Aula092_Computador computador = new Aula092_Computador("Macbook Pro 14 Polegadas M6",25000);
        Aula092_Tomate tomate = new Aula092_Tomate("Tomate Italiano", 16);
        Aula092_Televisao tv = new Aula092_Televisao("Samsung 50\" ",5000);

        System.out.println("\n++++++++++++++++++++\n");
        Aula092_CalculadoraImposto.calcularImposto(computador);
        System.out.println("\n++++++++++++++++++++\n");
        Aula092_CalculadoraImposto.calcularImposto(tomate);
        System.out.println("\n++++++++++++++++++++\n");
        Aula092_CalculadoraImposto.calcularImposto(tv);
    }
}
