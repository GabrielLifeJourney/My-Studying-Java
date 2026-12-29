package test;

import dominio.Aula159_Aluno;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Aula159_SerializacaoTest01 {
    public static void main(String[] args) {
        Aula159_Aluno aluno = new Aula159_Aluno(1L, "William Suane", "123412121");
        serializar(aluno);
        deserializar();
    }

    private static void serializar(Aula159_Aluno aluno) {
        Path path = Paths.get("pasta/aluno.ser");
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(path))) {
            oos.writeObject(aluno);
            System.out.println("Objeto serializado com sucesso");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void deserializar() {
        Path path = Paths.get("pasta/aluno.ser");
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(path))) {
            Aula159_Aluno aluno = (Aula159_Aluno) ois.readObject();
            System.out.println(aluno);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}