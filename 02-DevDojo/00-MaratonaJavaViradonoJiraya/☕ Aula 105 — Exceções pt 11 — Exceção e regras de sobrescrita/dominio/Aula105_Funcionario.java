package dominio;

import java.io.*;

public class Aula105_Funcionario extends Aula105_Pessoa {
    public void salvar() throws Aula105_LoginInvalidoException, FileNotFoundException{
        System.out.println("Salvando funcionario");
    }
}
