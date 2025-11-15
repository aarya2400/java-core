package Interfaces;

public class DomesticDog implements Domestic {
    @Override
    public void makeSound(){
        System.out.println("Bhow bhow");
    }

    @Override
    public void beFriendly() {
        System.out.println("I'm a friendly dog");
    }

    @Override
    public void goHome(){
       System.out.println("Going home");
    }
}
