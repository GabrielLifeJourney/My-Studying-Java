package dominio;

public class Aula090_Tomate extends Aula090_Produto {
    public static final double IMPOSTO_POR_CENTO = 0.06;
    public Aula090_Tomate(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando o Imposto do Tomate");
        return this.valor * IMPOSTO_POR_CENTO;
    }
}
