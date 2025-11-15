package Interfaces;

public class VehicleCar implements Vehicle{
    private double speed;
    public VehicleCar(double speed){
        this.speed = speed;

    }
    @Override
    public double getSpeed(){
        return speed;
    }
}
