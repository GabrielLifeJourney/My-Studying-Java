package test;

import dominio.Aula161_Smartphone;

public class Aula161_EqualsTest01 {
    public static void main(String[] args) {
        Aula161_Smartphone s1 = new Aula161_Smartphone("1ABC1", "iPhone");
        Aula161_Smartphone s2 = new Aula161_Smartphone("1ABC1", "iPhone");
        System.out.println(s1.equals(s2));
    }
}