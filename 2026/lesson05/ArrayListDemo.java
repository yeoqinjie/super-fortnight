import java.util.ArrayList;
import java.util.Collections;

/** Lesson 5: arrays versus ArrayList. */
public class ArrayListDemo {
    public static void main(String[] args) {
        // Array: fixed size
        int[] scores = {72, 85, 64, 91};
        int total = 0;
        for (int s : scores) {
            total += s;
        }
        System.out.println("Array average: " + (double) total / scores.length);

        // ArrayList: grows and shrinks
        ArrayList<String> stations = new ArrayList<>();
        stations.add("Jurong East");
        stations.add("Bukit Batok");
        stations.add("Bukit Gombak");
        stations.add(1, "Clementi");          // insert at index 1
        stations.remove("Bukit Gombak");      // remove by value

        System.out.println("Size: " + stations.size());
        for (int i = 0; i < stations.size(); i++) {
            System.out.println(i + ": " + stations.get(i));
        }
        Collections.sort(stations);
        System.out.println("Sorted: " + stations);
        System.out.println("Contains Clementi? " + stations.contains("Clementi"));
    }
}
