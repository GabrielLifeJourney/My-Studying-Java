package dominio;

public class Aula084_Gerente extends Aula084_Funcionario {
    public Aula084_Gerente(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public String toString() {
        return "Aula084_Gerente{" +
                "nome='" + nome + '\'' +
                ", salario=" + salario +
                '}';
    }
}
