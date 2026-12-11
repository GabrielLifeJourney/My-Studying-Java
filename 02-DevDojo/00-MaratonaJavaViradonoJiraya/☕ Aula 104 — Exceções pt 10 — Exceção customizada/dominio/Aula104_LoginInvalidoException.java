package dominio;

public class Aula104_LoginInvalidoException extends Exception {
    public Aula104_LoginInvalidoException() {
        super("Login Invalido");
    }

    public Aula104_LoginInvalidoException(String message) {
        super(message);
    }
}
