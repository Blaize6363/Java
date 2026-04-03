
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Program {

    public static void main(String[] args) {
        // Test your program here!
        HashMap<String, String> weapons = new HashMap<>();
        weapons.put("Kris", "Wood Blade");
        weapons.put("Susie", "Mane Axe");
        weapons.put("Ralsei", "Red Scarf");
        weapons.put("Noelle", "Snow Ring");
        printKeys(weapons);
        printKeysWhere(weapons, "S");
        printValuesOfKeysWhere(weapons, "S");
    }

    public static void printKeys(HashMap<String, String> hashMap) {
        System.out.println(hashMap.keySet());
    }

    public static void printKeysWhere(HashMap<String, String> hashMap, String text) {
        System.out.println(
                hashMap.keySet().stream().filter(k -> k.toLowerCase()
                .contains(text.toLowerCase())).collect(Collectors.toSet())
        );
    }

    public static void printValuesOfKeysWhere(HashMap<String, String> hashMap, String text) {
        for(Map.Entry<String, String> entry : hashMap.entrySet()) {
            if(entry.getKey().toLowerCase().contains(text.toLowerCase())) {
                System.out.println(entry.getValue());
            }
        }
    }
}
