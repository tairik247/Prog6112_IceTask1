package com.mycompany.inheritance;

public class Dog extends Animal {
    private boolean trained;

    public Dog(String name, int age, boolean trained) {
        super(name, age);
        this.trained = trained;
    }

    @Override
    public String move() {
        return "run";
    }

    @Override
    public String speak() {
        return "woof";
    }

    public String describe() {
        return "Dog " + super.basicInfo() + " likes to " + move();
    }
}
