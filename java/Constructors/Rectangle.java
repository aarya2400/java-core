package Constructors;

public class Rectangle {
    // constructor chaining
    int width;
    int height;
    public Rectangle(){
        this(0, 0);
    }
    public Rectangle(int width, int height){
        this.width = width;
        this.height = height;
    }

    public void print(){
        System.out.println("width= " + width + " height : " + height);
    }


}
