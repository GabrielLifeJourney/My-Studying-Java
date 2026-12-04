package dominio;

public abstract class Aula085_Funcionario {
    protected String nome;
    protected double salario;

    public Aula085_Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
        calculaBonus();
    }
    public abstract void calculaBonus();
}
