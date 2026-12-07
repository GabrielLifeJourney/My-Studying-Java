package dominio;

public abstract class Aula091_Produto implements Aula091_Taxavel {
    protected String nome;
    protected double valor;

    public Aula091_Produto(String nome, double valor) {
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
