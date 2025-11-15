public class VariableScope {

    public static int g = 5; // g has global scope
    public static void main(String[] args) {
        int x = 5; // local scope within main method


        if(x==5){ // block starts here
            int y=10; // y has block scppe within if statements
            System.out.println(y); // y can be accessed here
        }// block ends here  y get destroyed

        System.out.println(x); // x can be accessed
        // System.out.println(y); y cant be accessed


        int age = 22;
        String name = "Aarya";
        System.out.printf("My name is %s and I am %d years old.", name, age);

        double price = 12.3454;
        System.out.printf("the price is $%.2f", price );

        System.out.printf("[%10d]", 24);
    } // x is destroyed here

    public static void random(){
        System.out.println(g); // global g is accessed
    }
}
