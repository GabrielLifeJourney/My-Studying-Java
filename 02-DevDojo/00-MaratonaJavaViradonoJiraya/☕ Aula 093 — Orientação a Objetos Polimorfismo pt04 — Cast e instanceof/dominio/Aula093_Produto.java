package dominio;

public abstract class Aula093_Produto implements Aula093_Taxavel {
    protected String nome;
    protected double valor;

    public Aula093_Produto(String nome, double valor) {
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
