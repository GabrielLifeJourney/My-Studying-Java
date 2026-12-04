package test;

import dominio.Aula086_Desenvolvedor;
import dominio.Aula086_Gerente;

public class Aula086_FuncionarioTest01 {
    public static void main(String[] args) {
        Aula086_Gerente gerente = new Aula086_Gerente("Nami",5000);
        Aula086_Desenvolvedor desenvolvedor = new Aula086_Desenvolvedor("Touya",12000);
        System.out.println(gerente);
        System.out.println(desenvolvedor);
        gerente.imprime();
        desenvolvedor.imprime();
    }
}
