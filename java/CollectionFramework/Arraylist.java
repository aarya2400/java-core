package CollectionFramework;
import java.util.ArrayList;

public class Arraylist {
    public static void main(String[] args) {
        ArrayList<Integer> num = new ArrayList<Integer>();
        num.add(1);
        num.add(2);
        num.add(3);
        System.out.println(num);

        // setting a value at specific index
        num.set(1, 4);  // we are replacing 2nd elemnet (as 0 indexing) i.e 2 with 4
        // 1 - index, 4 - new val to be put at that indx ,

        System.out.println(num);

        // get elem at a indx
        int secnum = num.get(1);
        System.out.println(secnum);


    }
}
