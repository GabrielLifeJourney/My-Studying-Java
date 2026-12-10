import java.io.File;
import java.io.IOException;

public class Aula097_ExceptionTest01 {
    public static void main(String[] args) {
        criarNovoArquivo();
    }
    private static void criarNovoArquivo(){
        File file = new File("Aula097_Arquivo\\teste.txt");
        try {
            boolean isCriado = file.createNewFile();
            System.out.println("Arquivo Criado"+isCriado);
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
