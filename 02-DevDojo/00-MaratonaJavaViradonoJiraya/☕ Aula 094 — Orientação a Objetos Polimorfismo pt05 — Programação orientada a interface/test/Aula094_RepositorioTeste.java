package test;

import repositorio.Aula094_Repositorio;
import servico.Aula094_RepositorioArquivo;
import servico.Aula094_RepositorioBancoDeDados;
import servico.Aula094_RepositorioMemoria;

import java.sql.Array;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Aula094_RepositorioTeste {
    public static void main(String[] args) {
        Aula094_Repositorio repositorio = new Aula094_RepositorioMemoria();
        repositorio.salva();
        List<String> list = new LinkedList<>();
        list.add("Goku");
        list.add("Vegetta");
        list.add("Kuririn");



    }
}
