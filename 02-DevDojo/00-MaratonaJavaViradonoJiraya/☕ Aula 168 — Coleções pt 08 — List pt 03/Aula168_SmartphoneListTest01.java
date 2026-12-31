import dominio.Aula168_Smartphone;

import java.util.ArrayList;
import java.util.List;

public class Aula168_SmartphoneListTest01 {
    public static void main(String[] args) {
        Aula168_Smartphone s1 = new Aula168_Smartphone("1ABC1", "iPhone");
        Aula168_Smartphone s2 = new Aula168_Smartphone("22222", "iPhone");
        Aula168_Smartphone s3 = new Aula168_Smartphone("33333", "Samsung");
        List<Aula168_Smartphone> smartphones = new ArrayList<>(6);
        smartphones.add(s1);
        smartphones.add(s2);
        smartphones.add(0,s3);

        //smartphones.clear();
        for(Aula168_Smartphone smartphone : smartphones) {
            System.out.println(smartphone);
        }

        Aula168_Smartphone s4 = new Aula168_Smartphone("2222233", "Pixel");
        //System.out.println(s4.equals(s2));
        System.out.println(smartphones.contains(s4));
        int indexSmartphone4 = smartphones.indexOf(s4);
        System.out.println(smartphones.get(indexSmartphone4));
    }
}
