/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeek9;

/**
 *
 * @author HP
 */

    class Vehicle {
    void cost() {
        System.out.println("The cost depends on the type of vehicle.");
    }
}

class Bus extends Vehicle {
    void display() {
        System.out.println("This is a Bus.");
    }
}

class Train extends Vehicle {
    void display() {
        System.out.println("This is a Train.");
    }
}

public class w91 {
    public static void main(String[] args) {
        Bus bus = new Bus();
        Train train = new Train();

        System.out.println("Bus Object:");
        bus.cost();
        bus.display();

        System.out.println("\nTrain Object:");
        train.cost();
        train.display();
    }
}
