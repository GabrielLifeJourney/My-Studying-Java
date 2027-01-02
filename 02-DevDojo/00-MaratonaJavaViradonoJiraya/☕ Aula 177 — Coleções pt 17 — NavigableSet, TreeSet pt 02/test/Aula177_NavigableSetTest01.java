package test;

import dominio.Aula177_Manga;
import dominio.Aula177_Smartphone;

import java.util.*;

class SmartphoneMarcaComparator2 implements Comparator<Aula177_Smartphone> {

    @Override
    public int compare(Aula177_Smartphone o1, Aula177_Smartphone o2) {
        return o1.getMarca().compareTo(o2.getMarca());
    }
}

class MangaPrecoComparator implements Comparator<Aula177_Manga> {

    @Override
    public int compare(Aula177_Manga o1, Aula177_Manga o2) {
        return Double.compare(o1.getPreco(),o2.getPreco()
        );
    }
}

public class Aula177_NavigableSetTest01 {
    public static void main(String[] args) {
        NavigableSet<Aula177_Smartphone> set = new TreeSet<>(new SmartphoneMarcaComparator2());
        Aula177_Smartphone smartphone = new Aula177_Smartphone("123", "Nokia");
        set.add(smartphone);
        System.out.println(set);
        NavigableSet<Aula177_Manga> mangas = new TreeSet<>( new MangaPrecoComparator());
        mangas.add(new Aula177_Manga(5L, "Hellsing Ultimate", 19.9, 0));
        mangas.add(new Aula177_Manga(1L, "Berserk", 9.5, 5));
        mangas.add(new Aula177_Manga(4L, "Pokemon", 3.2, 0));
        mangas.add(new Aula177_Manga(3L, "Attack on titan", 11.20, 2));
        mangas.add(new Aula177_Manga(2L, "Dragon boll Z", 2.99, 0));
        mangas.add(new Aula177_Manga(10L, "Aaragon", 10.0, 0));

        for (Aula177_Manga manga : mangas) {
            System.out.println(manga);
        }

        Aula177_Manga yuyu = new Aula177_Manga(21L, "Yuyu Hakusho", 3.2, 5);

        // lower <-
        // floor <=
        // higher >
        // ceiling >=
        System.out.println("----------------");
        System.out.println(mangas.lower(yuyu));
        System.out.println(mangas.floor(yuyu));
        System.out.println(mangas.higher(yuyu));
        System.out.println(mangas.ceiling(yuyu));

        System.out.println(mangas.size());
        System.out.println(mangas.pollLast());
        System.out.println(mangas.size());


    }
}