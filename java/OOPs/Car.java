package OOPs;

public class Car {
    int speed;
    int gear;
    int year ;
    String name;
    void changeGear(int newGear){
        gear = newGear;
    }

    void speedUp(int incr){
        speed= speed+ incr;
    }

    void brake(int decr){
        speed = speed - decr;
    }

    int getSpeed(){
        return speed;

    }

}
