import java.util.Arrays;

/** Lesson 8: inheritance, super, Comparable<T>. */
class Person {
    private final String name;

    Person(String name) { this.name = name; }
    String getName() { return name; }

    @Override
    public String toString() { return name; }
}

class Student extends Person implements Comparable<Student> {
    private final int studentNumber;

    Student(String name, int studentNumber) {
        super(name);
        this.studentNumber = studentNumber;
    }

    @Override
    public String toString() { return super.toString() + " (" + studentNumber + ")"; }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(studentNumber, other.studentNumber);
    }
}

public class People {
    public static void main(String[] args) {
        Student[] class1 = {
            new Student("Wei Jie", 1042),
            new Student("Siti", 1007),
            new Student("Arjun", 1023)
        };
        Arrays.sort(class1);
        System.out.println(Arrays.toString(class1));
    }
}
