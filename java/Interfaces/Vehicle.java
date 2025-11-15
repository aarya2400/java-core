package Interfaces;
// default methods in interface demo

public interface Vehicle {
    double getSpeed();

    default String getFuelType(){
        return "Petrol";
    }

    default void printSpeed(){
        System.out.println("The speed is: " + getSpeed());
    }
}
