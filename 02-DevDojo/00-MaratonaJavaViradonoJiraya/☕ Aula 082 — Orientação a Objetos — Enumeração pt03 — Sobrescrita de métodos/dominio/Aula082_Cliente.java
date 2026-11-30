package dominio;

public class Aula082_Cliente {
    private String nome;
    private Aula082_TipoCliente tipoCliente;
    private Aula082_TipoPagamento tipoPagamento;

    public Aula082_Cliente(String nome, Aula082_TipoCliente tipoCliente, Aula082_TipoPagamento tipoPagamento) {
        this.nome = nome;
        this.tipoCliente = tipoCliente;
        this.tipoPagamento = tipoPagamento;
    }

    @Override
    public String toString() {
        return "Aula082_Cliente{" +
                "nome='" + nome + '\'' +
                ", tipoCliente=" + tipoCliente.getNomeRelatorio() +
                ", tipoClienteInt=" + tipoCliente.getValor() +
                ", tipoPagamento=" + tipoPagamento +
                '}';
    }
}
