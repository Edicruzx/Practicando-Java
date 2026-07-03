package org.example.basic.c08_oop;

public class AccessModifiers {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        Product product = new Product("Mouse", 79.90);

        System.out.println();
        System.out.println("== Access Modifiers ==");
        System.out.println(product.getName() + " cuesta " + product.getPrice());
    }

    public static class Product {
        private final String name;
        private final double price;

        public Product(String name, double price) {
            this.price = price;
            this.name = name;

        }

        public String getName() {

            return name;
        }

        public double getPrice() {

            return price;
        }
    }
}