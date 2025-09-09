package com.mycompany.inheritance;

public class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String move() {
        return "move";
    }

    public String speak() {
        return "...";
    }

    public String basicInfo() {
        return name + "(" + age + ")";
    }
}
