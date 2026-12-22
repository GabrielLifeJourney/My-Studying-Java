// File
// FileWriter
// FileReader
// BufferedWriter
// BufferedReader

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Aula139_FileWriter01 {
    public static void main(String[] args) {
        File file = new File("file.txt");
        try (FileWriter fw = new FileWriter(file, true);) {
            fw.write("O Devdojo e lindo, e o melhor curso do Braill!!!\nContinuando a cantoria \n");
            fw.flush();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
