package CollectionFramework;
import java.util.LinkedList;

public class Linkedlist {
    public static void main(String[] args) {
        // This LinkedList here is the collection name ---not class name
        LinkedList<Integer> nums = new LinkedList<>();
        nums.add(2);
        nums.add(1);
        nums.add(3);
        System.out.println(nums);

        // get element
        int f = nums.get(0);
        System.out.println(f);

        // add element to index
        nums.add(1, 10);  // index = 1, val - 10
        System.out.println(nums);
        
        // removing element at index
        nums.remove(2);
        System.out.println(nums);
    }
}
