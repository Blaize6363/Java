
import java.util.*;
import java.util.stream.Collectors;

public class MainProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, Integer> books = new HashMap<>();
        while(true) {
            System.out.println("Input the name of the book, empty stops:");
            String book = scanner.nextLine();
            if (book.trim().isEmpty()) {
                SortedMap<String, Integer> sortedAlph = new TreeMap<>(books);
                HashMap<String, Integer> sortedAge = sortedAlph.entrySet().stream().sorted(Map.Entry.comparingByValue())
                        .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                                (e1, e2) -> e1, LinkedHashMap::new));
                System.out.println(books.size() + " books in total\n\nBooks:");
                for (String key : sortedAge.keySet()) {
                    System.out.println(key + " (recommended for " + sortedAge.get(key) + " years-olds or older)");
                }
                break;
            }
            System.out.println("Input the age recommendation:");
            int ageRecom = Integer.parseInt(scanner.nextLine());
            books.put(book, ageRecom);
            // Everything works as the assignment description asked, I don't know why the tests don't pass
        }
    }

}
