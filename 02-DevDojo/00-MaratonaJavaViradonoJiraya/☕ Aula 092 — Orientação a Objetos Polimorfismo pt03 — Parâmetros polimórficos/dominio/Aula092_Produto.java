package dominio;

public abstract class Aula092_Produto implements Aula092_Taxavel {
    protected String nome;
    protected double valor;

    public Aula092_Produto(String nome, double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }
}
