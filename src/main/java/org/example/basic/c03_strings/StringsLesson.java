package org.example.basic.c03_strings;

public class StringsLesson {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        String text = "  Aprendiendo Java  ";

        System.out.println();
        System.out.println("== Strings ==");
        System.out.println("Original: [" + text + "]");
        System.out.println("trim: [" + text.trim() + "]");
        System.out.println("length: " + text.length());
        System.out.println("upper: " + text.toUpperCase());
        System.out.println("contains Java: " + text.contains("Java"));
        System.out.println("replace: " + text.replace("Java", "POO"));
    }
}