package CollectionFramework;
import java.util.HashSet;
import java.util.Set;
import java.util.HashSet;

public class SetOperations {

    public static void main(String[] args) {

        Set<Integer> set1 = new HashSet<>();
        set1.add(1);
        set1.add(2);
        set1.add(3);
        set1.add(4);

        Set<Integer> set2 = new HashSet<>();
        set2.add(7);
        set2.add(4);
        set2.add(5);
        set2.add(6);
        set2.add(8);

       // set1.addAll(set2);
        //System.out.println("Union of 2 sets " + set1);

       // set1.retainAll(set2);
        //System.out.println("Intersection of set "+set1);

        set1.removeAll(set2);
        System.out.println("Difference in set1 - set 2 "+ set1);


    }

}
