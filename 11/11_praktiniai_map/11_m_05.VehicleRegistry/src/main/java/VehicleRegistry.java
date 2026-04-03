import java.util.HashMap;

public class VehicleRegistry {

    private HashMap<LicensePlate, String> registeredVehicles = new HashMap();

    public boolean add(LicensePlate licensePlate, String owner) {
        if (registeredVehicles.containsKey(licensePlate)) {
            return false;
        } else {
            registeredVehicles.put(licensePlate, owner);
            return true;
        }
    }

    public String get(LicensePlate licensePlate) {
        return registeredVehicles.get(licensePlate);
    }

    public boolean remove(LicensePlate licensePlate) {
        if(registeredVehicles.containsKey(licensePlate)) {
            registeredVehicles.remove(licensePlate);
            return true;
        } else {
            return false;
        }
    }

    public void printLicensePlates() {
        registeredVehicles.keySet().forEach(System.out::println);
    }

    public void printOwners() {
        registeredVehicles.values().stream().distinct().forEach(System.out::println);
    }
}
