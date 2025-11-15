package AbstractClass;

public class Main {
    public static void main(String[] args) {
        // abstract class method implementing by dog class object dg
        Dog dg = new Dog();
        dg.makeSound();

        // abstract methods in abstract class
        Shape circle = new Circle(5);
// circle is object of Circle class but of Shape type
        circle.area();


    }


}
