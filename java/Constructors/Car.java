package Constructors;

public class Car {
    private String make;
    private String model;
    private int year;

    // parameterized constructor
    //public Interfaces.Car(String make, String model, int year){
    //    this.make = make;
      //  this.model = model;
        //this.year = year;
    //}

    // default constructor
   // sets make, model , year to default values
    // i.e null, null, 0
    public void printInfo(){
        System.out.println("make "+ make);
        System.out.println("model: "+model);
        System.out.println("year: "+ year);
    }
}
