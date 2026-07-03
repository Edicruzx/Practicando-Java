package org.example.basic.c08_oop;

public class Classes {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        User user = new User("Ana", "ana@example.com");

        System.out.println();
        System.out.println("== Classes ==");
        user.sayHello();
    }

    static class User {
        private final String name;
        private final String email;

        User(String name, String email) {
            this.name = name;
            this.email = email;
        }

        void sayHello() {
            System.out.println("Hola, soy " + name + " y mi correo es " + email);
        }
    }
}