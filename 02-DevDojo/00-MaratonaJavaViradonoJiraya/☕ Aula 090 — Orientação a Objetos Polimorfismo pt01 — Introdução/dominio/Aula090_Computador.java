package dominio;

public class Aula090_Computador extends Aula090_Produto {
    public static final double IMPOSTO_POR_CENTO = 0.21;
    public Aula090_Computador(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando o Imposto do Computador");
        return this.valor * IMPOSTO_POR_CENTO;
    }

}






