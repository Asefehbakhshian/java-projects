package com.javacourse;
class Student4 {
    int id;
    String name;
    Student4(int id, String name) {
        this.id = id;
        this.name = name;
    }
    // Copy Constructor
    Student4(Student4 s) {
        this.id = s.id;
        this.name = s.name;
    }
    void display() {
        System.out.println(id + " " + name);
    }
    public static void main(String[] args) {
        Student4 s1 = new Student4(101, "John");
        // Copy values from s1
        Student4 s2 = new Student4(s1);
        s1.display();
        s2.display();
    }
}