import java.util.ArrayList;

public class Lists {
    public static void main(String[] args) {
        
        ArrayList<String> list = new ArrayList<>();
        
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        
        // Iterating using a For-Each loop
        // System.out.println("Using a for-each loop");
        // for (String fruit : list) {
        //     System.out.println(fruit);
        // }

        // Iterating using an Iterator
        // Forward traversal
        // Iterator<String> iterator = list.iterator();
        // while (iterator.hasNext()) {
        //     System.out.println(iterator.next());
        // }
        // Forward and Backward traversal
        // ListIterator<String> listiterator = list.listIterator();
        // System.out.println("Forward Traversal");
        // while (listiterator.hasNext()) {
        //     System.out.println(listiterator.next());
        // }
        // System.out.println("Backward Traversal");
        // while (listiterator.hasPrevious()) {
        //     System.out.println(listiterator.previous());
        // }

        // Using Java Streams
        System.out.println("Using Java Streams");
        list.stream().forEach(System.out::println);
    }
}