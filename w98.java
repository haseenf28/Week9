/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeek9;

/**
 *
 * @author HP
 */
abstract class Appliance {
    String brand;
    int power;

    Appliance(String brand, int power) {
        this.brand = brand;
        this.power = power;
    }

    abstract void turnOn();
    abstract void turnOff();
}

class WashingMachine extends Appliance {

    WashingMachine(String brand, int power) {
        super(brand, power);
    }

    @Override
    void turnOn() {
        System.out.println(brand + " Washing Machine is now ON.");
    }

    @Override
    void turnOff() {
        System.out.println(brand + " Washing Machine is now OFF.");
    }
}

class Refrigerator extends Appliance {

    Refrigerator(String brand, int power) {
        super(brand, power);
    }

    @Override
    void turnOn() {
        System.out.println(brand + " Refrigerator is now ON.");
    }

    @Override
    void turnOff() {
        System.out.println(brand + " Refrigerator is now OFF.");
    }
}

public class w98 {
    public static void main(String[] args) {
        WashingMachine wm = new WashingMachine("LG", 1500);
        Refrigerator rf = new Refrigerator("Samsung", 800);

        wm.turnOn();
        wm.turnOff();

        rf.turnOn();
        rf.turnOff();
    }
}


   