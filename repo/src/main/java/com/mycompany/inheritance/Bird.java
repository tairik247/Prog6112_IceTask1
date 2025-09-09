package com.mycompany.inheritance;

public class Bird extends Animal {
    private double wingspan;

    public Bird(String name, int age, double wingspan) {
        super(name, age);
        this.wingspan = wingspan;
    }

    public double getWingspan() {
        return wingspan;
    }

    public void setWingspan(double wingspan) {
        this.wingspan = wingspan;
    }

    @Override
    public String move() {
        return "fly";
    }

    @Override
    public String speak() {
        return "chirp";
    }

    public String describe() {
        return "Bird " + super.basicInfo() + " likes to " + move();
    }
}
