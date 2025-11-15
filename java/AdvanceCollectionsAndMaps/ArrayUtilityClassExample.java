package AdvanceCollectionsAndMaps;
import java.util.Arrays;

public class ArrayUtilityClassExample {
    public static void main(String[] args) {
        int[] arr = { 5, 2, 9, 1, 5};
        System.out.println("Source array " + Arrays.toString(arr));

        Arrays.sort(arr);
        System.out.println("Sorted array " + Arrays.toString(arr));

        int index = Arrays.binarySearch(arr,5);
        System.out.println("index of 5 " + index);

        Arrays.fill(arr, 8);
        System.out.println("Array filled with '8' " + Arrays.toString(arr));

    }

}
