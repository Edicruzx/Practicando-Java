package org.example.basic.c06_loops;

public class Loops {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        System.out.println();
        System.out.println("== Loops ==");

        for (int i = 1; i <= 3; i++) {
            System.out.println("for: " + i);
        }

        int counter = 1;
        while (counter <= 3) {
            System.out.println("while: " + counter);
            counter++;
        }
    }
}