package Interfaces;
// an interface cam implement other interface too by using extends keyword
public interface Mammal extends Animal {
    void giveBirth();
    // any class that implements mammal must also implement animal
    // i.e all methods from both interfaces must be overriden by that class


}
