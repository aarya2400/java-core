package Constructors;

public class Coordinates {
    private int x;
    private int y;
    // we have many constructors but they must have diff params
    public Coordinates(){
        x = 10;
        y = 12;
    }

    public Coordinates(int x, int y ){
        this.x = x;
        this.y = y;
    }

    public void printInfo(){
        System.out.println( "x : " + x + " y: " + y);
    }
}
