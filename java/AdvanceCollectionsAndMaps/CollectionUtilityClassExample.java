package AdvanceCollectionsAndMaps;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public class CollectionUtilityClassExample {
    public static void main(String[] args) {
        List<Integer> nums  = Arrays.asList(3,1,4,1,5,9,2,6,5,3,5);
        System.out.println("Source numbers : " + nums);

        Collections.sort(nums);
        System.out.println("Sorted numbers " + nums);

        int index = Collections.binarySearch(nums, 3);
        System.out.println("index of first entry of '3' " + index);

        Collections.reverse(nums);
        System.out.println("Reversed numbers " + nums);

        Collections.shuffle(nums);
        System.out.println("Shuffled numbers " + nums);

        Collections.fill(nums, 0);
        System.out.println("Filled with '0' numbers " + nums);

    }
}
