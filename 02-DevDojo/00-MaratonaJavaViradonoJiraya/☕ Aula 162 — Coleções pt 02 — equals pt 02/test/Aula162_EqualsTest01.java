package test;

import dominio.Aula162_Smartphone;

public class Aula162_EqualsTest01 {
    public static void main(String[] args) {
        Aula162_Smartphone s1 = new Aula162_Smartphone("1ABC1", "iPhone");
        Aula162_Smartphone s2 = new Aula162_Smartphone("1ABC1", "iPhone");
        System.out.println(s1.equals(s2));
    }
}