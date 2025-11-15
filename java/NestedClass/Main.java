package NestedClass;

public class Main {
    public static void main(String[] args) {

        // instance initialization method ex
        InstanceInitialization example = new InstanceInitialization();

        //static initialization method ex
        System.out.println(" Static initialization "+StaticInitialization.x + " "+ StaticInitialization.y);


        // static nested class
       // OuterClass.NestedClass nestedClass = new OuterClass.NestedClass();
       // nestedClass.display();

        // inner class
       // OuterClass outerclass = new OuterClass();
       // OuterClass.InnerClass innerclass = outerclass.new InnerClass();
       // innerclass.display();


        // local inner class
        //new OuterClass().display();


        // getter setter ex
       /* GetterSetter person = new GetterSetter();
        person.setName("Aarya J");
        person.setAge(21);
        System.out.println("Name: " + person.getName());
        System.out.println("age: " + person.getAge());
        */
    }
}
