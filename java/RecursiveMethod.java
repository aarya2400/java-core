public class RecursiveMethod {
    public static void main(String[] args) {
        int factOf5 = factorial(5);
        System.out.println("Factorial of 5 = "+ factOf5);


        // variable argumnets ex
        printNumbers();
        printNumbers(5);
        printNumbers(1,2,3,4,56,4);
    }
    public static int factorial (int n){
        if (n==0){
            return 1;
        } else {
            return n * factorial(n-1);
        }
    }
    // variable arguments ex
    public static void printNumbers(int... numbers){
        for(int num : numbers){
            System.out.println(num);
        }
    }
}
