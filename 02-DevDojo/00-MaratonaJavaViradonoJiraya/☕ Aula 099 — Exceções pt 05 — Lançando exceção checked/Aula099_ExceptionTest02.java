import java.io.File;
import java.io.IOException;

public class Aula099_ExceptionTest02 {
    public static void main(String[] args) throws IOException{
        criarNovoArquivo();
    }

    private static void criarNovoArquivo() throws IOException {
        File pasta = new File("Aula099_Arquivo");
        if (!pasta.exists()) {
            pasta.mkdirs();
        }

        File file = new File(pasta, "teste.txt");
        try {
            boolean isCriado = file.createNewFile();
            System.out.println("Arquivo Criado: " + isCriado);
        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }
}