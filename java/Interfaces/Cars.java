package Interfaces;

public class Cars implements Drivable{
    @Override  // imp to show these methods from interface are overriden
    public void start(){
        System.out.println("Car has started");
    }
    @Override
    public void stop(){
        System.out.println("Car has stopped");
    }

}
