package dominio;

public enum Aula083_TipoCliente {
    PESSOA_FISICA(1,"Pessoa Fisica"),
    PESSOA_JURIDICA(2, "Pessoa Juridica");

    private final int valor;
    private String nomeRelatorio;

    Aula083_TipoCliente(int valor, String nomeRelatorio){
        this.valor = valor ;
        this.nomeRelatorio = nomeRelatorio;
    }

    public static Aula083_TipoCliente tipoClientePorNomeRelatorio(String nomeRelatorio){
        for (Aula083_TipoCliente TipoCliente : values()) {
            if (TipoCliente.getNomeRelatorio().equals(nomeRelatorio)){
                return TipoCliente;
            }
        }
        return null;
    }

    public int getValor() {
        return valor;
    }

    public String getNomeRelatorio() {
        return nomeRelatorio;
    }
}
