package CollectionFramework;
import java.util.HashMap;
import java.util.Map;

public class HashmapExample {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Alice", 25);
        map.put("Bob", 30);
        map.put("Charlie", 35);
        System.out.println(map);

        Integer age = map.get("Bob");
        System.out.println("Bob's age is "+ age);

        Integer removeAge = map.remove("Charlie");
        System.out.println("Removed age (Charlie" + removeAge);
        System.out.println(map);
    }
}
