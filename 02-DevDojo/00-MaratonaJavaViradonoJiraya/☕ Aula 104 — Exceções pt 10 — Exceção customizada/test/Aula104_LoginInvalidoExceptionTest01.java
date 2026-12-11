package test;

import dominio.Aula104_LoginInvalidoException;

import java.util.Scanner;

public class Aula104_LoginInvalidoExceptionTest01 {
    public static void main(String[] args) {
        try {
            logar();
        } catch (Aula104_LoginInvalidoException e) {
            e.printStackTrace();
        }
    }
    private static void logar() throws Aula104_LoginInvalidoException{
        Scanner teclado = new Scanner(System.in);
        String usernameDB = "Goku";
        String senhaDB = "ssj";
        System.out.println("Usuario: ");
        String usernameDigitado = teclado.nextLine();
        System.out.println("Senha: ");
        String senhaDigitada = teclado.nextLine();
        if(!usernameDB.equals(usernameDigitado)||!senhaDB.equals(senhaDigitada)){
            throw new Aula104_LoginInvalidoException("Usuario ou senha invalidos");
        }
        System.out.println("Usuario logado com sucesso");
    }
}
