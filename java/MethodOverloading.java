public class MethodOverloading {
    public static void main(String[] args) {
        System.out.println(add(1,2));
        System.out.println(add(1.2, 2.4));

        //pass by value ex
        int x = 10;
        System.out.println("Before calling change method , x = "+x);
        changeVal(x);
        System.out.println("After calling method changeVal, x= "+x);

        // pass by refernce ex
        int[] numbers = {1,2,3};
        System.out.println("Before calling method changeArr, numbers[0] = " + numbers[0]);
        changeArr(numbers);
        System.out.println("After calling method changeArr, numbers[0] = " + numbers[0]);
    }

    public static int add (int a, int b){
        return a+b;
    }
    public static double add(double a, double b){
        return a+b;
    }

    // pass by val ex
    public static void changeVal(int num){
        num = num+10;
        System.out.println("Inside method changeval, x= "+num);
    }
    // pass by refernce
    public static void changeArr(int[] array){
        array[0] = array[0] + 10;
        System.out.println("Inside method changeArr, array[0] = " + array[0]);
    }
}
