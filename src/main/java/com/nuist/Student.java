package com.nuist;

public class Student extends Person {
    double score;

    public Student(String name, int age, double score) {
        this.name = name;
        this.age = age;
        this.score = score;
    }
    public Student() {
        super();
    }
    public void show() {
        System.out.println("name: " + name);
        System.out.println("age: " + age);
        System.out.println("score: " + score);
    }
}
