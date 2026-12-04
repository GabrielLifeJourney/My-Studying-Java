package test;

import dominio.Aula087_DataBaseLoader;
import dominio.Aula087_FileLoader;

public class Aula087_DataLoaderTest01 {
    public static void main(String[] args) {
        Aula087_DataBaseLoader databaseloader = new Aula087_DataBaseLoader();
        Aula087_FileLoader fileloader = new Aula087_FileLoader();
        databaseloader.load();
        fileloader.load();
    }
}
