package test;

import dominio.Aula175_Manga;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Aula175_SetTest01 {
    public static void main(String[] args) {
        Set<Aula175_Manga> mangas = new LinkedHashSet<>();
        mangas.add(new Aula175_Manga(5L, "Hellsing Ultimate", 19.9, 0));
        mangas.add(new Aula175_Manga(1L, "Berserk", 9.5, 5));
        mangas.add(new Aula175_Manga(4L, "Pokemon", 3.2, 0));
        mangas.add(new Aula175_Manga(3L, "Attack on titan", 11.20, 2));
        mangas.add(new Aula175_Manga(2L, "Dragon boll Z", 2.99, 0));

        for (Aula175_Manga manga : mangas) {
            System.out.println(manga);
        }


    }
}
