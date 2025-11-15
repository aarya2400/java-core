package Constructors;

public class Person {
    String name;// instance variable
    int age;

    // constructor - parameterized
    // public constructor
    public Person (String name, int age){
        this.name = name;
        // when we wanna use instance variables of object , we use this keyword
        // here we saying, we wanna use instance variable name , and not the one sent in parameters of constructor
        // we wanna asign the constructor parameter name to the instance variable name
        this.age = age;
    }
}
