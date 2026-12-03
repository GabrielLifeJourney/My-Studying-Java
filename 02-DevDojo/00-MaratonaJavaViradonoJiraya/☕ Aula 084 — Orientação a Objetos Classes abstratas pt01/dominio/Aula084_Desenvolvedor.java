package dominio;

public class Aula084_Desenvolvedor extends Aula084_Funcionario {
    public Aula084_Desenvolvedor(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public String toString() {
        return "Aula084_Desenvolvedor{" +
                "nome='" + nome + '\'' +
                ", salario=" + salario +
                '}';
    }
}
