package Abstraction;
abstract class Vehicle {
    abstract void start();  // abstract method (no body)

    void fuelType() {       // concrete method
        System.out.println("Vehicle uses fuel.");
    }
}

class Car extends Vehicle {

    void start() {
        System.out.println("Car starts with a key.");
    }
}

class Bike extends Vehicle {

    void start() {
        System.out.println("Bike starts with a self-start button.");
    }
}

public class AbstractClass {
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        v1.start();   // "Car starts with a key."
        v2.start();   // "Bike starts with a self-start button."
        v1.fuelType();
        v2.fuelType();
    }
}

