package test;

import dominio.Aula105_Funcionario;
import dominio.Aula105_LoginInvalidoException;
import dominio.Aula105_Pessoa;

import java.io.FileNotFoundException;

public class Aula105_SobrescritaComExeptionTest01 {
    public static void main(String[] args) {
        Aula105_Pessoa pessoa = new Aula105_Pessoa();
        Aula105_Funcionario funcionario = new Aula105_Funcionario();

        try {
            funcionario.salvar();
        } catch (Aula105_LoginInvalidoException | FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
