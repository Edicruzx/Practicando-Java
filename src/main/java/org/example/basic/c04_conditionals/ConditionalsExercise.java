package org.example.basic.c04_conditionals;

public class ConditionalsExercise {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        int age = 19;
        boolean hasTicket = true;

        System.out.println();
        System.out.println("== Conditionals Exercise ==");
        if (age >= 18 && hasTicket) {
            System.out.println("Puede ingresar");
        } else {
            System.out.println("No puede ingresar");
        }
    }
}