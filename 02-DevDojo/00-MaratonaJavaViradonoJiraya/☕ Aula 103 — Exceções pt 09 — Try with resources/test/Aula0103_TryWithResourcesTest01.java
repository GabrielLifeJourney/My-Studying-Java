package test;

import dominio.Aula103_Leitor1;
import dominio.Aula103_Leitor2;

import java.io.*;

public class Aula0103_TryWithResourcesTest01 {
    public static void main(String[] args) {
        lerArquivo();
    }

    public static void lerArquivo() {

        try (Aula103_Leitor1 leitor1 = new Aula103_Leitor1();Aula103_Leitor2 leitor2 = new Aula103_Leitor2()) {

        } catch (IOException e) {

        }
    }

    public static void lerArquivo2() {
        Reader reader = null;
        try {
            reader = new BufferedReader(new FileReader("teste.txt"));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
