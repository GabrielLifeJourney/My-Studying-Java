package test;

import dominio.Aula171_Manga;

import java.util.*;

class MangaByIdComparator implements Comparator<Aula171_Manga> {
    @Override
    public int compare(Aula171_Manga manga1, Aula171_Manga manga2) {
        return manga1.getId().compareTo(manga2.getId());
    }
}

public class Aula171_MangaSortTest01 {
    public static void main(String[] args) {
        List<Aula171_Manga> mangas = new ArrayList<>(6);
        mangas.add(new Aula171_Manga(5L, "Hellsing Ultimate", 19.9));
        mangas.add(new Aula171_Manga(1L, "Berserk", 9.5));
        mangas.add(new Aula171_Manga(4L, "Pokemon", 3.2));
        mangas.add(new Aula171_Manga(3L, "Attack on titan", 11.20));
        mangas.add(new Aula171_Manga(2L, "Dragon boll Z", 2.99));

        for (Aula171_Manga aula171Manga : mangas) {
            System.out.println(aula171Manga);
        }

        Collections.sort(mangas);
        System.out.println("\n-----------\n");
        for (Aula171_Manga aula171Manga : mangas) {
            System.out.println(aula171Manga);
        }

       // Collections.sort(mangas, new MangaByIdComparator());
        mangas.sort(new MangaByIdComparator());
        System.out.println("\n-----------\n");
        for (Aula171_Manga aula171Manga : mangas) {
            System.out.println(aula171Manga);
        }
    }
}