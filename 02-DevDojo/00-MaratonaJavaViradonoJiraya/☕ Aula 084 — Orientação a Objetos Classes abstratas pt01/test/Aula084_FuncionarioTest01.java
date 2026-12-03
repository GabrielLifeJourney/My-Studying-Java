package test;

import dominio.Aula084_Desenvolvedor;
import dominio.Aula084_Funcionario;
import dominio.Aula084_Gerente;

public class Aula084_FuncionarioTest01 {
    public static void main(String[] args) {
        Aula084_Gerente gerente = new Aula084_Gerente ("Nami",5000);
        Aula084_Desenvolvedor desenvolvedor = new Aula084_Desenvolvedor("Touya",12000);
        System.out.println(gerente);
        System.out.println(desenvolvedor);

    }
}
