package org.example.basic.c07_functions;

public class Functions {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        System.out.println();
        System.out.println("== Functions ==");
        greet("Java");
        System.out.println("Suma: " + add(8, 12));
    }

    public static void greet(String name) {
        System.out.println("Hola, " + name);
    }

    public static int add(int a, int b) {
        return a + b;
    }
}