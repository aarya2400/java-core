package Interfaces;
// static methods in interface
public interface Shape {

    double getArea();
    static Shape createCircle( double radius){
        return new Circle(radius);
    }
    static void print(){
        System.out.println("Hello");
    }
}
