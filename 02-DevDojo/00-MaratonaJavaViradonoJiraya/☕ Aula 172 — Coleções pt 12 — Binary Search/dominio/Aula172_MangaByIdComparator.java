package dominio;

import java.util.Comparator;

public class Aula172_MangaByIdComparator implements Comparator<Aula172_Manga> {
    @Override
    public int compare(Aula172_Manga manga1, Aula172_Manga manga2) {
        return manga1.getId().compareTo(manga2.getId());
    }
}