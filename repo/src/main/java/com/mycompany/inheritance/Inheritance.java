package com.mycompany.inheritance;

import java.util.ArrayList;

public class Inheritance {

    // Utility Method (Q5)
    public static void ageUp(Animal a, int years) {
        a.setAge(a.getAge() + years);
    }

    public static void main(String[] args) {
        // Q1 & Q2: Creating Dog, Cat, Bird
        Dog rex = new Dog("Rex", 2, true);
        Cat kitty = new Cat("Whiskers", 3);
        Bird sky = new Bird("Sky", 1, 1.5);

        // Q3: Describe
        System.out.println(rex.describe());
        System.out.println(kitty.describe());
        System.out.println(sky.describe());

        // Q4: Polymorphism demo
        var zoo = new ArrayList<Animal>();
        zoo.add(new Animal("Skye", 3));
        zoo.add(new Dog("Rex", 2, true));
        zoo.add(new Cat("Milo", 4));
        zoo.add(new Bird("Tweety", 1, 0.8));

        for (Animal a : zoo) {
            System.out.println(a.getName() + " -> " + a.move() + " / " + a.speak());
        }

        // Q5: Information hiding in action
        System.out.println("Before aging: " + sky.getAge());
        ageUp(sky, 3);
        System.out.println("After aging: " + sky.getAge());
    }
}
