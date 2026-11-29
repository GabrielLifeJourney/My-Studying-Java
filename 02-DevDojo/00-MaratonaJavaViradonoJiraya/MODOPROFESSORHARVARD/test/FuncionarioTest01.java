package test;

import dominio.Funcionario;

public class FuncionarioTest01 {
    public static void main(String[] args) {
        Funcionario func1 = new Funcionario();
        Funcionario func2 = new Funcionario();

        func1.nome = "Carlos";
        func1.salario = 3000.0;
        func1.idade = 28;

        func2.nome = "Ana";
        func2.salario = 4500.0;
        func2.idade = 32;

        func1.salario = 3500.0;

        System.out.println("--- Funcionário 1 ---");
        System.out.println("Nome: " + func1.nome + " Idade: " + func1.idade + " Salário: R$ " + func1.salario);

        System.out.println("\n--- Funcionário 2 ---");
        System.out.println("Nome: " + func2.nome + " Idade: " + func2.idade + " Salário: R$ " + func2.salario);
    }
}
