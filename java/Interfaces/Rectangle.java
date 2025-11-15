package Interfaces;
// class with many interfaces
public class Rectangle implements Drawable, Movable{

    @Override
    public void draw() {
        System.out.println("Drawing a rectangle");
    }
    @Override
    public void move(){
        System.out.println("Moving a rectangle");
    }
}
