package test;

import dominio.Aula089_DataBaseLoader;
import dominio.Aula089_DataLoader;
import dominio.Aula089_FileLoader;

public class Aula089_DataLoaderTest01 {
    public static void main(String[] args) {
        Aula089_DataBaseLoader databaseloader = new Aula089_DataBaseLoader();
        Aula089_FileLoader fileloader = new Aula089_FileLoader();
        databaseloader.load();
        fileloader.load();

        databaseloader.remove();
        fileloader.remove();

        databaseloader.checkPermission();
        fileloader.checkPermission();

        Aula089_DataLoader.retrieveMaxDataSize();
        Aula089_DataBaseLoader.retrieveMaxDataSize();
    }
}
