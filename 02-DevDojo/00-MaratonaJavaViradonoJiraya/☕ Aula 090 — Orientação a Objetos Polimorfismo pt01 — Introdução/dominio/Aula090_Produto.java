package dominio;

public abstract class Aula090_Produto implements Aula090_Taxavel {
    protected String nome;
    protected double valor;

    public Aula090_Produto(String nome, double valor) {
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
