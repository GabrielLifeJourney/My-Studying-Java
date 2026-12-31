package test;

import java.util.ArrayList;
import java.util.List;

public class Aula166_ListTest01 {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(16); // 1.5
        nomes.add("William");
        nomes.add("DevDojo Academy");

        for (String nome: nomes) {
            System.out.println(nome);
        }
        nomes.add("Suane");
        System.out.println("\n-----------\n");
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println(nomes.get(i));
        }
    }
}
