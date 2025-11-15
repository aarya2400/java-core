package Interfaces;

public class Main {
    public static void main(String[] args) {
        // one class implements one interface
        Drivable drivable = new Cars();
        drivable.start();
        drivable.stop();

        // class with many interface
        Rectangle r1 = new Rectangle();
        r1.draw();
        r1.move();

        //interface extends other interface which is implemented by a class
        Dog dog = new Dog();
        dog.makeSound();
        dog.giveBirth();

        // an interface can extend many interfaces
        // that interface is implemented by a class
        DomesticDog domesticdog = new DomesticDog();
        domesticdog.makeSound();
        domesticdog.beFriendly();
        domesticdog.goHome();

        // default interface method example
        VehicleCar mycar = new VehicleCar(120.0);
        mycar.printSpeed();
        System.out.println("Fuel type " + mycar.getFuelType()); // default implemtation

        // static methods in interface example
        // no need to create objects to call these methods
        Shape circle = Shape.createCircle(5);
        double circleArea = circle.getArea();
        System.out.println("circle area "+ circleArea);
        Shape.print();
    }
}
