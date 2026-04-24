package com.nuist;

public class Person {
    String name;
    int age;



    public void show() {
        System.out.println("name: " + name);
        System.out.println("age: " + age);

    }
    public Person(String name, int age, double score) {
        this.name = name;
        this.age = age;
    }
    public Person(String name) {
        this.name = name;
    }
    public Person() {
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }

}
