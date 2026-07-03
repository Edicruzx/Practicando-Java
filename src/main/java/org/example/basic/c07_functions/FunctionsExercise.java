package org.example.basic.c07_functions;

public class FunctionsExercise {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        System.out.println();
        System.out.println("== Functions Exercise ==");
        System.out.println("Area rectangulo: " + rectangleArea(8, 5));
        System.out.println("Es par 10: " + isEven(10));
    }

    public static int rectangleArea(int width, int height) {
        return width * height;
    }

    public static boolean isEven(int value) {
        return value % 2 == 0;
    }
}