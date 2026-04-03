
import java.util.ArrayList;
import java.util.HashMap;

public class DictionaryOfManyTranslations {
    private HashMap<String, ArrayList<String>> dictionary = new HashMap<>();
    private ArrayList<String> wordTranslations;

    public void add(String word, String translation) {
        if (dictionary.containsKey(word)) {
            wordTranslations.add(translation);
        } else {
            wordTranslations = new ArrayList<>();
            wordTranslations.add(translation);
            dictionary.put(word, wordTranslations);
        }
    }

    public ArrayList<String> translate(String word) {
        ArrayList<String> empty = new ArrayList<>();
        return dictionary.getOrDefault(word, empty);
    }

    public void remove(String word) {
        dictionary.remove(word);
    }
}
