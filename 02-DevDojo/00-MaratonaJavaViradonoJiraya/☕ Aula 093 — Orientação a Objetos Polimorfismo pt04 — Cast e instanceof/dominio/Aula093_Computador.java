package dominio;

public class Aula093_Computador extends Aula093_Produto {
    public static final double IMPOSTO_POR_CENTO = 0.21;
    public Aula093_Computador(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando o Imposto do Computador");
        return this.valor * IMPOSTO_POR_CENTO;
    }

}






