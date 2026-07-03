package org.example;

import org.example.basic.c00_helloworld.HelloWorld;
import org.example.basic.c01_beginner.BeginnerExercises;
import org.example.basic.c01_beginner.DataTypes;
import org.example.basic.c01_beginner.VariablesAndConstants;
import org.example.basic.c02_operators.Operators;
import org.example.basic.c03_strings.StringsLesson;
import org.example.basic.c04_conditionals.Conditionals;
import org.example.basic.c04_conditionals.ConditionalsExercise;
import org.example.basic.c05_structures.ArraysAndLists;
import org.example.basic.c06_loops.Loops;
import org.example.basic.c06_loops.LoopsExercise;
import org.example.basic.c07_functions.Functions;
import org.example.basic.c07_functions.FunctionsExercise;
import org.example.basic.c08_oop.AccessModifiers;
import org.example.basic.c08_oop.Classes;
import org.example.basic.c08_oop.ClassesExercise;
import org.example.basic.c08_oop.Inheritance;

public class Main {
    public static void main(String[] args) {
        System.out.println("Java desde cero - indice de practica");
        System.out.println("-------------------------------------");

        HelloWorld.demo();
        DataTypes.demo();
        VariablesAndConstants.demo();
        BeginnerExercises.demo();
        Operators.demo();
        StringsLesson.demo();
        Conditionals.demo();
        ConditionalsExercise.demo();
        ArraysAndLists.demo();
        Loops.demo();
        LoopsExercise.demo();
        Functions.demo();
        FunctionsExercise.demo();
        Classes.demo();
        ClassesExercise.demo();
        AccessModifiers.demo();
        Inheritance.demo();
    }
}