package test;

import java.util.*;

public class Aula112_DateTest01 {
    public static void main(String[] args) {
        Date date = new Date();
        date.setTime(date.getTime() + 3_600_000);
        System.out.println(date);
    }
}
