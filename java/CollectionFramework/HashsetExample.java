package CollectionFramework;
import java.util.HashSet;

public class HashsetExample {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(3);
        System.out.println(set);

        // contains
        boolean containsTwo = set.contains(2);
        System.out.println(containsTwo);
        //remove
        set.remove(2);
        System.out.println(set);
     }
}
