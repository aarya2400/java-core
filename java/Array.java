import java.util.Arrays;

public class Array {
    public static void main(String[] args) {
        int[] integers = new int[5];
        System.out.println("Array of integer elements: " + Arrays.toString(integers));

        double[] doubles = new double[2];
        System.out.println("Array of double elements: " + Arrays.toString(doubles));

        boolean[] booleans = new boolean[2]; // default = false
        System.out.println("Array of boolean elements : "+ Arrays.toString(booleans));

        String[] s = new String[4]; // def = null
        System.out.println("Array of string elements: " + Arrays.toString(s));

        // other ways to initialize declare arrays
        int[] arr = {1,2,3,4,6};
        System.out.println("Array of arr elements: " + Arrays.toString(arr));
        int[] example ;
        example = new int[] { 1,2,3,4,5};
        System.out.println("Array of example elements: " + Arrays.toString(example));

        // accessing array elements
        System.out.println("First ele of example array : "+example[0]);
        // modifying
        example[0] = 24;
        System.out.println("First ele of example array : "+example[0]);

        //iterating through array
        for(int i =0; i< example.length; i++){
            System.out.println(example[i]);
        }

        //for each loop
        for (int element : example){
            System.out.println(element);
        }
        // sort array
        int[] qpp = { 5,6,2,1,3,4};
        Arrays.sort(qpp);
        System.out.println("the elements of sorted array " + Arrays.toString(qpp));
        System.out.println("length of qpp " + qpp.length);

        // binary search
        int searchkey = 6;
        int index = Arrays.binarySearch(qpp, searchkey);
        if(index >=0){
            System.out.println("element " + searchkey+ " found at " + index  );
        }else {
            System.out.println("The element " + searchkey + "is not found ");
        }
// 2d arrayss


    }
}
