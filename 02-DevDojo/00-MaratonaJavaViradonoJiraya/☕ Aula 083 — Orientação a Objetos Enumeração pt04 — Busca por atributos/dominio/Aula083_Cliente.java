package dominio;

public class Aula083_Cliente {
    private String nome;
    private Aula083_TipoCliente tipoCliente;
    private Aula083_TipoPagamento tipoPagamento;

    public Aula083_Cliente(String nome,Aula083_TipoCliente  tipoCliente,Aula083_TipoPagamento  tipoPagamento) {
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
