package test;

import dominio.Aula174_Manga;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Aula174_IteratorTest01 {
    public static void main(String[] args) {
        List<Aula174_Manga> mangas = new LinkedList<>();
        mangas.add(new Aula174_Manga(5L, "Hellsing Ultimate", 19.9, 0));
        mangas.add(new Aula174_Manga(1L, "Berserk", 9.5, 5));
        mangas.add(new Aula174_Manga(4L, "Pokemon", 3.2, 0));
        mangas.add(new Aula174_Manga(3L, "Attack on titan", 11.20, 2));
        mangas.add(new Aula174_Manga(2L, "Dragon boll Z", 2.99, 0));

//        Iterator<Aula174_Manga> mangaIterator = mangas.iterator();
//        while (mangaIterator.hasNext()){
//            Aula174_Manga manga = mangaIterator.next();
//            if(manga.getQuantidade() == 0) {
//                mangaIterator.remove();
//            }
//        }
        mangas.removeIf(manga -> manga.getQuantidade() == 0);
        System.out.println(mangas);
    }
}
