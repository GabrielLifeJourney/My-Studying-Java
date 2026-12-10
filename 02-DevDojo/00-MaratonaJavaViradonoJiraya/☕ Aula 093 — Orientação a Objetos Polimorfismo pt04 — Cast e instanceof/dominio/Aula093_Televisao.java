package dominio;

public class Aula093_Televisao extends Aula093_Produto {
    public static final double IMPOSTO_POR_CENTO = 0.21;
    public Aula093_Televisao(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando o Imposto da Televisao");
        return this.valor * IMPOSTO_POR_CENTO;
    }
}
