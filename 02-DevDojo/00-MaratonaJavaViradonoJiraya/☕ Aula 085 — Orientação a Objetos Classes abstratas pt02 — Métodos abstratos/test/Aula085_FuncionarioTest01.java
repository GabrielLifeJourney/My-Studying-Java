package test;

import dominio.Aula085_Desenvolvedor;
import dominio.Aula085_Gerente;

public class Aula085_FuncionarioTest01 {
    public static void main(String[] args) {
        Aula085_Gerente gerente = new Aula085_Gerente("Nami",5000);
        Aula085_Desenvolvedor desenvolvedor = new Aula085_Desenvolvedor("Touya",12000);
        System.out.println(gerente);
        System.out.println(desenvolvedor);

    }
}
