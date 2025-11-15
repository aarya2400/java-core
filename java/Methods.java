public class Methods {
    public static void main(String[] args) {
        double radius = 3;
        double circleArea = calculateCircleArea(radius);
        System.out.println(circleArea);

        int a = 5;
        int b = 8;
        int sumnum = sum(a,b);
        System.out.println(sumnum);
    }
    // below is an ex of method
    // public - makes method accessible outside class
    // static - specifies method belongs to class , NOT instance of class
    // double - return type
    public static double calculateCircleArea(double radius){
        double area = 3.14 * radius * radius;
        return area;
    }

    public static int sum (int a, int b){
        return a+b;
    }
}
