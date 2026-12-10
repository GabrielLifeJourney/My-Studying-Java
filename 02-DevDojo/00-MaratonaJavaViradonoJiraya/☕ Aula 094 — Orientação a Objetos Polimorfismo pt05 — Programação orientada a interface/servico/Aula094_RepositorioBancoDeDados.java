package servico;

import repositorio.Aula094_Repositorio;

public class Aula094_RepositorioBancoDeDados implements Aula094_Repositorio {
    @Override
    public void salva() {
        System.out.println("Salvando no Banco de Dados");
    }
}
