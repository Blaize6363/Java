import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Human implements Comparable<Human>{

    private int wage;
    private String name;
//    private List<Human> humans = new ArrayList<>();

    public Human(String name, int wage) {
        this.name = name;
        this.wage = wage;
//        humans.add(this);
    }

    public String getName() {
        return name;
    }

    public int getWage() {
        return wage;
    }


    @Override
    public String toString() {
        return name + " " + wage;
    }


    @Override
    public int compareTo(Human o) {
        if (wage < o.getWage()) {
            return 1;
        } else if (wage > o.getWage()) {
            return -1;
        } else {
            return 0;
        }
    }
}
