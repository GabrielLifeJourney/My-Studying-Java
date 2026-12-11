package dominio;

public class Aula105_LoginInvalidoException extends Exception {
    public Aula105_LoginInvalidoException() {
        super("Login Invalido");
    }

    public Aula105_LoginInvalidoException(String message) {
        super(message);
    }
}
