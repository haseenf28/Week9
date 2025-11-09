/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeek9;

/**
 *
 * @author HP
 */
class Student {
    int rollNo;
    String name;
    double marks;
    static String schoolName;

    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    static void changeSchoolName(String newName) {
        schoolName = newName;
    }

    void display() {
        System.out.println("Roll No: " + rollNo + ", Name: " + name + ", Marks: " + marks + ", School: " + schoolName);
    }
}

public class w910 {
    public static void main(String[] args) {
        Student.changeSchoolName("ABC High School");

        Student s1 = new Student(1, "Alice", 90);
        Student s2 = new Student(2, "Bob", 85);

        s1.display();
        s2.display();

        Student.changeSchoolName("XYZ International School");

        s1.display();
        s2.display();
    }
}


