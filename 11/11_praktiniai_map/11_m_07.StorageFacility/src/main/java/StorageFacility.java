import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class StorageFacility {

    private HashMap<String, ArrayList<String>> storage = new HashMap<>();
    private ArrayList<String> items;

    public void add(String unit, String item) {
        if (storage.containsKey(unit)) {
            storage.get(unit).add(item);
        } else {
            items = new ArrayList<>();
            items.add(item);
            storage.put(unit, items);
        }
    }

    public ArrayList<String> contents(String storageUnit) {
        ArrayList<String> empty = new ArrayList<>();
        return storage.getOrDefault(storageUnit, empty);
    }

    public void remove(String storageUnit, String item) {
        for (int i = 0; i < storage.get(storageUnit).size(); i++) {
            if (storage.get(storageUnit).get(i).equals(item)) {
                storage.get(storageUnit).remove(i);
                break;
            }
        }
    }

    public ArrayList<String> storageUnits() {
        ArrayList<String> units = new ArrayList<>();
        List<String> sadge = storage.keySet().stream().toList();
        int count = 0;
        for (String key : storage.keySet()) {
            if (!storage.get(key).isEmpty()) {
                units.add(sadge.get(count));
            }
            count++;
        }
        return units;
    }
}
