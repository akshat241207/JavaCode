package Abstraction;

abstract class Vehicle {
    abstract void start();

    void fuel(){
        System.out.println("filling fuel...");
    }
}

class car extends Vehicle{
    void start(){
        System.out.println("The car is started");
    }

    public static void main(String[] args) {
        car c = new car();
        c.fuel();
        c.start();
    }
}
