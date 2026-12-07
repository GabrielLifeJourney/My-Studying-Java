package dominio;

public class Aula091_Tomate extends Aula091_Produto {
    public static final double IMPOSTO_POR_CENTO = 0.06;
    private String dataValidade;

    public Aula091_Tomate(String nome, double valor) {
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
