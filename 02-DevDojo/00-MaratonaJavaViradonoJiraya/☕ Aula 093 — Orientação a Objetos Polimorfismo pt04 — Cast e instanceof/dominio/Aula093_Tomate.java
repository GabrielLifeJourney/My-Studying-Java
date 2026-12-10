package dominio;

public class Aula093_Tomate extends Aula093_Produto {
    public static final double IMPOSTO_POR_CENTO = 0.06;
    private String dataValidade;

    public Aula093_Tomate(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando o Imposto do Tomate");
        return this.valor * IMPOSTO_POR_CENTO;
    }

    public String getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(String dataValidade) {
        this.dataValidade = dataValidade;
    }
}
