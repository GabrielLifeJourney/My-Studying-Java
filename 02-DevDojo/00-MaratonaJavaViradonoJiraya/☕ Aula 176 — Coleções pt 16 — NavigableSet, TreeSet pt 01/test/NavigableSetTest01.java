package test;

import dominio.Aula175_Manga;
import dominio.Aula176_Manga;
import dominio.Aula176_Smartphone;

import java.util.*;

class SmartphoneMarcaComparator implements Comparator<Aula176_Smartphone> {

    @Override
    public int compare(Aula176_Smartphone o1, Aula176_Smartphone o2) {
        return o1.getMarca().compareTo(o2.getMarca());
    }
}

public class NavigableSetTest01 {
    public static void main(String[] args) {
        NavigableSet<Aula176_Smartphone> set = new TreeSet<>(new SmartphoneMarcaComparator());
        Aula176_Smartphone smartphone = new Aula176_Smartphone("123", "Nokia");
        set.add(smartphone);
        System.out.println(set);
        NavigableSet<Aula176_Manga> mangas = new TreeSet<>();
        mangas.add(new Aula176_Manga(5L, "Hellsing Ultimate", 19.9, 0));
        mangas.add(new Aula176_Manga(1L, "Berserk", 9.5, 5));
        mangas.add(new Aula176_Manga(4L, "Pokemon", 3.2, 0));
        mangas.add(new Aula176_Manga(3L, "Attack on titan", 11.20, 2));
        mangas.add(new Aula176_Manga(2L, "Dragon boll Z", 2.99, 0));
        mangas.add(new Aula176_Manga(10L, "Aaragon", 2.99, 0));

        for (Aula176_Manga manga : mangas) {
            System.out.println(manga);
        }


    }
}