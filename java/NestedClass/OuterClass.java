package NestedClass;
// static nested class demo

/*
public class OuterClass {
    static class NestedClass{

        public void display(){
            System.out.println("Hello from static nested class");
        }
    }
}
*/

//inner class demo
/*
public class OuterClass {
     class InnerClass{

        public void display(){
            System.out.println("Hello from inner class");
        }
    }
}
*/

// local inner class demo
public class OuterClass {

        public void display(){
            class LocalInnerClass{
                public void display(){
                    System.out.println("Hello from local inner class");
                }

        }
            LocalInnerClass localinnerclass = new LocalInnerClass();
            localinnerclass.display();
    }


}