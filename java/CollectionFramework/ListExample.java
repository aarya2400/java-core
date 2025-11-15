package CollectionFramework;
import java.util.ArrayList;
import java.util.List;
public class ListExample {
    public static void main(String[] args) {
        List<String> mylist = new ArrayList<>();
        mylist.add("Apple");
        mylist.add("Banana");
        mylist.add("Cherry");

        mylist.add(1, "Blueberry");
        System.out.println(mylist);

        mylist.remove(1);
        System.out.println(mylist);

        // remove by value
        mylist.remove("Apple");
        System.out.println(mylist);

        // retrieve elemnet
        String element = mylist.get(1);
        System.out.println("second element "+element);

        // find index of element
        int idx = mylist.indexOf("Cherry");
        System.out.println("index of cherry "+idx);

        // check if a element is present in list
        boolean containsCherry = mylist.contains("Cherry");
        System.out.println("Contains cherry " + containsCherry);
    }

}
