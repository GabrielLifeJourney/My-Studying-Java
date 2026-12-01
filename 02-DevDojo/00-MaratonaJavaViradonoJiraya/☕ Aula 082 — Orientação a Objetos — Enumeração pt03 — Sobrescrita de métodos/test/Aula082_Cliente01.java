package test;

import dominio.Aula082_Cliente;
import dominio.Aula082_TipoCliente;
import dominio.Aula082_TipoPagamento;

public class Aula082_Cliente01 {
    public static void main(String[] args) {
        Aula082_Cliente cliente1 = new Aula082_Cliente("Tsubasa", Aula082_TipoCliente.PESSOA_FISICA, Aula082_TipoPagamento.DEBITO);
        Aula082_Cliente cliente2 = new Aula082_Cliente("Akira", Aula082_TipoCliente.PESSOA_JURIDICA, Aula082_TipoPagamento.CREDITO);

        System.out.println(cliente1);
        System.out.println(cliente2);
        System.out.println(Aula082_TipoPagamento.DEBITO.calcularDesconto(100));
        System.out.println(Aula082_TipoPagamento.CREDITO.calcularDesconto(100));
    }
}
