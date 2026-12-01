import java.util.HashSet;

public class Sets {
    public static void main(String[] args) {
        
        HashSet<String> set = new HashSet<>();
        set.add("Java");
        set.add("Python");
        set.add("C++");

        // Iterating Using For-Each loop
        // System.out.println("Using For-Each Loop");
        // for (String language : set) {
        //     System.out.println(language);
        // }

        // Iterating Using Iterator
        // System.out.println("Using Iterator");
        // Iterator<String> iterator = set.iterator();
        // while (iterator.hasNext()) {
        //     System.out.println(iterator.next());
        // }

        // Iterating Using Streams
        System.out.println("Using Java Streams");
        set.stream().forEach(System.out::println);
    }
}
