package test;

import dominio.Aula083_Cliente;
import dominio.Aula083_TipoCliente;
import dominio.Aula083_TipoPagamento;

public class Aula083_Cliente01 {
    public static void main(String[] args) {
        Aula083_Cliente cliente1 = new Aula083_Cliente("Tsubasa", Aula083_TipoCliente.PESSOA_FISICA, Aula083_TipoPagamento.DEBITO);
        Aula083_Cliente cliente2 = new Aula083_Cliente("Akira", Aula083_TipoCliente.PESSOA_JURIDICA, Aula083_TipoPagamento.CREDITO);

        System.out.println(cliente1);
        System.out.println(cliente2);
        System.out.println(Aula083_TipoPagamento.DEBITO.calcularDesconto(100));
        System.out.println(Aula083_TipoPagamento.CREDITO.calcularDesconto(100));
        Aula083_TipoCliente TipoCliente2 = Aula083_TipoCliente.tipoClientePorNomeRelatorio("Pessoa Fisica");
        System.out.println(TipoCliente2);
    // cinsera opinião bizarro.
    }
}
