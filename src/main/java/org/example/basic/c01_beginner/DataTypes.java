package org.example.basic.c01_beginner;

public class DataTypes {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        int age = 20;
        long population = 8_100_000_000L;
        double price = 19.99;
        boolean active = true;
        char initial = 'J';
        String language = "Java";

        System.out.println();
        System.out.println("== Data Types ==");
        System.out.println("int: " + age);
        System.out.println("long: " + population);
        System.out.println("double: " + price);
        System.out.println("boolean: " + active);
        System.out.println("char: " + initial);
        System.out.println("String: " + language);
    }
}