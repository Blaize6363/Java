
import java.util.Objects;

public class LicensePlate{
    // don't modify existing parts of this class

    // these instance variables have been defined as final, meaning 
    // that once set, their value can't be changed
    private final String liNumber;
    private final String country;

    public LicensePlate(String country, String liNumber) {
        this.liNumber = liNumber;
        this.country = country;
    }

    public String getLicensePlateNumber() {
        return liNumber;
    }

    public String getCountryCode() {
        return country;
    }

    @Override
    public String toString() {
        return country + " " + liNumber;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        LicensePlate test = (LicensePlate) obj;
        return Objects.equals(liNumber, test.getLicensePlateNumber()) && Objects.equals(country, test.getCountryCode());
    }

    @Override
    public int hashCode() {
        return Objects.hash(liNumber, country);
    }

}
