package dominio;

import java.util.Objects;

public class Aula174_Manga implements Comparable<Aula174_Manga> {
    private Long id;
    private String nome;
    private double preco;
    private int quantidade;

    public Aula174_Manga(Long id, String nome, double preco) {
        Objects.requireNonNull(id, "Id não pode ser null");
        Objects.requireNonNull(nome, "nome não pode ser null");
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public Aula174_Manga(Long id, String nome, double preco, int quantidade) {
        this(id, nome, preco);
        this.quantidade = quantidade;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Aula174_Manga that = (Aula174_Manga) o;
        return Double.compare(preco, that.preco) == 0
                && quantidade == that.quantidade
                && Objects.equals(id, that.id)
                && Objects.equals(nome, that.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, preco, quantidade);
    }

    @Override
    public String toString() {
        return "Aula174_Manga{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", preco=" + preco +
                ", quantidade=" + quantidade +
                '}';
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public int compareTo(Aula174_Manga outroManga) {
        return this.nome.compareTo(outroManga.getNome());
    }
}