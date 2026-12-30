import java.util.ArrayList;
import java.util.List;

public class Aula167_ListTest01 {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(16);
        List<String> nomes2 = new ArrayList<>(16);
        nomes.add("William");
        nomes.add("DevDojo");
        nomes.add("Suane");
        nomes.add("Academy");

       // System.out.println(nomes.remove("william"));
        nomes.addAll(nomes2);

        for (String nome: nomes) {
            System.out.println(nome);
        }
        System.out.println("\n-----------\n");


        int size = nomes.size();
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println(nomes.get(i));
        }

        List<Integer> numeros = new ArrayList<>();
        numeros.add(1);
    }
}
