package org.example.basic.c06_loops;

public class LoopsExercise {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        int number = 7;

        System.out.println();
        System.out.println("== Loops Exercise ==");
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }
}