package org.example.basic.c05_structures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArraysAndLists {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        int[] scores = {15, 18, 12, 20};
        List<String> topics = new ArrayList<>(Arrays.asList("variables", "operadores", "strings"));
        topics.add("poo");

        System.out.println();
        System.out.println("== Structures ==");
        System.out.println("Primer puntaje: " + scores[0]);
        System.out.println("Temas: " + topics);
    }
}