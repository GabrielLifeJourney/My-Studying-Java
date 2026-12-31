package test;

import dominio.Aula170_Manga;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Aula170_MangaSortTest01 {
    public static void main(String[] args) {
        List<Aula170_Manga> mangas = new ArrayList<>(6);
        mangas.add(new Aula170_Manga(5L,"Hellsing Ultimate", 19.9));
        mangas.add(new Aula170_Manga(1L,"Berserk", 9.5));
        mangas.add(new Aula170_Manga(4L,"Pokemon", 3.2));
        mangas.add(new Aula170_Manga(3L,"Attack on titan", 11.20));
        mangas.add(new Aula170_Manga(2L,"Dragon boll Z", 2.99));
        for (Aula170_Manga aula170Manga : mangas) {
            System.out.println(aula170Manga);
        }
        Collections.sort(mangas);
        System.out.println("\n-----------\n");
        for (Aula170_Manga aula170Manga : mangas) {
            System.out.println(aula170Manga);
        }

    }
}
