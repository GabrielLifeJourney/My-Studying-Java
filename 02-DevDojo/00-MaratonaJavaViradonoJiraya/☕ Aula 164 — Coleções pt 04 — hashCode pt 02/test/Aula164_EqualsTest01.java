package test;

import dominio.Aula164_Smartphone;

public class Aula164_EqualsTest01 {
    public static void main(String[] args) {
        Aula164_Smartphone s1 = new Aula164_Smartphone("1ABC1", "iPhone");
        Aula164_Smartphone s2 = new Aula164_Smartphone("1ABC1", "iPhone");
        System.out.println(s1.equals(s2));
    }
}