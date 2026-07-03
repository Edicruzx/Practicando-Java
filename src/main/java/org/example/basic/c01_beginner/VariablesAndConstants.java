package org.example.basic.c01_beginner;

public class VariablesAndConstants {
    private static final double PI = 3.14159;

    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        String name = "Eduardo";
        int level = 1;
        level++;

        System.out.println();
        System.out.println("== Variables and Constants ==");
        System.out.println("Nombre: " + name);
        System.out.println("Nivel actual: " + level);
        System.out.println("PI: " + PI);
    }
}