package com.mbi.springboot;

public class Student { //model class

    private String name;

    public Student() { // constructor
        System.out.println("Constructor Called");
    }

    public void setName(String name) { //setter method, initializes the object 
        this.name = name;
    }

    // Initialization Method
    public void init() {
        System.out.println("Init Method Called");
    }

    // Destroy Method
    public void destroy() {
        System.out.println("Destroy Method Called");
    }

    public void display() {
        System.out.println("Student Name : " + name);
    }
}