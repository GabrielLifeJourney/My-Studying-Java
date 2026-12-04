package test;

import dominio.Aula088_DataBaseLoader;
import dominio.Aula088_FileLoader;

public class Aula088_DataLoaderTest01 {
    public static void main(String[] args) {
        Aula088_DataBaseLoader databaseloader = new Aula088_DataBaseLoader();
        Aula088_FileLoader fileloader = new Aula088_FileLoader();
        databaseloader.load();
        fileloader.load();

        databaseloader.remove();
        fileloader.remove();

        databaseloader.checkPermission();
        fileloader.checkPermission();
    }
}
