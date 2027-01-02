package test;

import dominio.Aula172_Manga;
import dominio.Aula172_MangaByIdComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Aula172_BinarySearchTest02 {
    public static void main(String[] args) {
        Aula172_MangaByIdComparator mangaByIdComparator = new Aula172_MangaByIdComparator();
        List<Aula172_Manga> mangas = new ArrayList<>(6);
        mangas.add(new Aula172_Manga(5L, "Hellsing Ultimate", 19.9));
        mangas.add(new Aula172_Manga(1L, "Berserk", 9.5));
        mangas.add(new Aula172_Manga(4L, "Pokemon", 3.2));
        mangas.add(new Aula172_Manga(3L, "Attack on titan", 11.20));
        mangas.add(new Aula172_Manga(2L, "Dragon boll Z", 2.99));

        mangas.sort(mangaByIdComparator);
        for (Aula172_Manga aula172Manga : mangas) {
            System.out.println(aula172Manga);
        }

        Aula172_Manga mangaToSearch = new Aula172_Manga(2L, "Dragon boll Z", 2.99);

        System.out.println(Collections.binarySearch(mangas, mangaToSearch, mangaByIdComparator));
    }
}