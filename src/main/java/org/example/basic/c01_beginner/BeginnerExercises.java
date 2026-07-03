package org.example.basic.c01_beginner;

public class BeginnerExercises {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        String product = "Laptop";
        int quantity = 3;
        double unitPrice = 2499.90;
        double total = quantity * unitPrice;

        System.out.println();
        System.out.println("== Beginner Exercises ==");
        System.out.printf("%s x%d = %.2f%n", product, quantity, total);
    }
}