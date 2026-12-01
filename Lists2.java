
import java.util.ArrayList;
import java.util.List;

public class Lists2 {
    public static void main(String[] args) {
        
        List<String> fruits1 = new ArrayList<>();

        fruits1.add("Apple");
        fruits1.add("Banana");

        System.out.println(fruits1.get(1));
        System.out.println(fruits1.contains("Pineapple"));

        List<String> fruits2 = new ArrayList<>();

        fruits2.add("Pineapple");
        fruits2.add("Jackfruit");

        System.out.println(fruits1.addAll(fruits2));
        System.out.println(fruits1);
    }
}