/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeek9;

/**
 *
 * @author HP
 */

    class University {
    String uniName;
    int ranking;

    University(String uniName, int ranking) {
        this.uniName = uniName;
        this.ranking = ranking;
    }
}

class Faculty extends University {
    String facultyName;

    Faculty(String uniName, int ranking, String facultyName) {
        super(uniName, ranking);
        this.facultyName = facultyName;
    }

    void Details() {
        System.out.println("Faculty Name: " + facultyName);
    }
}

class Department extends Faculty {
    String deptName;
    String chairman;

    Department(String uniName, int ranking, String facultyName, String deptName, String chairman) {
        super(uniName, ranking, facultyName);
        this.deptName = deptName;
        this.chairman = chairman;
    }

    void Details() {
        System.out.println("Department Name: " + deptName);
        System.out.println("Chairman: " + chairman);
    }

    void Display() {
        super.Details();
        this.Details();
    }
}

 public class w92 {
    public static void main(String[] args) {
        Department dept = new Department("ABC University", 5, "Computer Science Faculty", "Software Engineering", "Dr. John Smith");
        dept.Display();
        System.out.println("University Ranking: " + dept.ranking);
    }
}

