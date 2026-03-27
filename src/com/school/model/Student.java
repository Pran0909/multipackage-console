package com.school.model;

public class Student {
    private int id;
    private String name;
    public int age;  // public example

    public Student(int id, String name, int age){
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public void display(){
        System.out.println(id + " " + name + " " + age);
    }
}
