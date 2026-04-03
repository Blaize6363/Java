
import java.util.HashMap;

public class Program {

    public static void main(String[] args) {
        // Test your program here!
        HashMap<String, Book> hashmap = new HashMap<>();
        hashmap.put("sense", new Book("Sensibility", 1811, "..."));
        hashmap.put("prejudice", new Book("pride", 1813, "...."));
        hashmap.put("happy", new Book("Don't let the pigeon drive the bus", 2003, "...."));
        printValueIfNameContains(hashmap, "ide");
    }

    public static void printValues(HashMap<String, Book> hashMap) {
        for (String key : hashMap.keySet()) {
            System.out.println(hashMap.get(key).toString());
        }
    }

    public static void printValueIfNameContains(HashMap<String, Book> hashMap, String text) {
        for (String key : hashMap.keySet()) {
            if(hashMap.get(key).getName().toLowerCase().contains(text.toLowerCase())) {
                System.out.println(hashMap.get(key).toString());
            }
        }
    }
}
