package NestedClass;

public class InstanceInitialization {
    int x;
    int y;
    { // instance initialization block
        x = 10;
        y = 20;
    }

    // constructor
    public InstanceInitialization(){
        System.out.println("In constructor , x = "+x+", y= " + y);
    }
}
