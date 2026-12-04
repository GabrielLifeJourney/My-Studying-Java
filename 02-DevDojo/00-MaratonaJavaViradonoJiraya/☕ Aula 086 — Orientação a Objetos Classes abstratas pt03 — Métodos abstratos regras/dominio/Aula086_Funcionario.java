package dominio;

public abstract class Aula086_Funcionario extends Aula086_Pessoa {
    protected String nome;
    protected double salario;

    public Aula086_Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
        calculaBonus();
    }

    @Override
    public void imprime() {
        System.out.println("Imprimindo...");
    }

    public abstract void calculaBonus();
}
