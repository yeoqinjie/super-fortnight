public class Fruit implements Comparable<Fruit> {
    private String name;

    public Fruit(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Compare fruits by the length of their names
    @Override
    public int compareTo(Fruit other) {
        return Integer.compare(name.length(), other.name.length());
    }

    @Override
    public String toString() {
        return name;
    }
}
