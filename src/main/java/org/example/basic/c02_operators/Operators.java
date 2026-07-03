package org.example.basic.c02_operators;

public class Operators {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        int a = 10;
        int b = 4;

        System.out.println();
        System.out.println("== Operators ==");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));
        System.out.println("a > b && b > 0 = " + (a > b && b > 0));
        System.out.println("++a = " + (++a));
        System.out.println("--b = " + (--b));
    }
}