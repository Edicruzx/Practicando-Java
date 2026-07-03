package org.example.basic.c08_oop;

public class Inheritance {
    public static void main(String[] args) {
        demo();
    }

    public static void demo() {
        Dog dog = new Dog("Firulais");
        Cat cat = new Cat("Michi");

        System.out.println();
        System.out.println("== Inheritance ==");
        dog.eat();
        dog.makeSound();
        cat.eat();
        cat.makeSound();
    }

    static class Animal {
        protected final String name;

        Animal(String name) {
            this.name = name;
        }

        void eat() {
            System.out.println("El animal con nombre " + name + " esta comiendo");
        }

        void makeSound() {
            System.out.println(name + " hace un sonido");
        }
    }

    static class Dog extends Animal {
        Dog(String name) {
            super(name);
        }

        @Override
        void makeSound() {
            System.out.println(name + " dice guau");
        }
    }

    static class Cat extends Animal {
        Cat(String name) {
            super(name);
        }

        @Override
        void makeSound() {
            System.out.println(name + " dice miau");
        }
    }
}