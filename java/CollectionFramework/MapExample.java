package CollectionFramework;
import java.util.HashMap;
import java.util.Map;

public class MapExample {
    public static void main(String[] args) {
        Map<String, String> studTeacher = new HashMap<>();
        studTeacher.put("John Doe", "Ms Smith");
        studTeacher.put("Jane Doe", "Ms Johnson");
        studTeacher.put("Jimmy Doe", "Ms Smith");

        System.out.println("John Doe's teacher " + studTeacher.get("John Doe"));
                                                                    // key
        System.out.println("Jane Doe's teacher " + studTeacher.get("Jane Doe"));
        System.out.println("Jimmy Doe's teacher " + studTeacher.get("Jimmy Doe"));
    }

}
