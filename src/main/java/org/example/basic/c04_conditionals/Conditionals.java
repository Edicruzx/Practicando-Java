package org.example.basic.c04_conditionals;

public class Conditionals {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        int score = 17;

        System.out.println();
        System.out.println("== Conditionals ==");
        if (score >= 18) {
            System.out.println("Excelente");
        } else if (score >= 13) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Necesita practicar mas");
        }

        String day = "SATURDAY";
        switch (day) {
            case "SATURDAY", "SUNDAY" -> System.out.println("Fin de semana");
            default -> System.out.println("Dia de estudio");
        }
    }
}