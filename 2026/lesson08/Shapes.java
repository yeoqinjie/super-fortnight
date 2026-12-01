import java.util.ArrayList;
import java.util.List;

/** Lesson 8: interface, abstract base class, polymorphism. */
interface Measurable {
    double area();
    double perimeter();
}

abstract class Shape implements Measurable {
    private final String name;

    protected Shape(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return String.format("%s: area=%.2f, perimeter=%.2f", name, area(), perimeter());
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override public double area() { return Math.PI * radius * radius; }
    @Override public double perimeter() { return 2 * Math.PI * radius; }
}

class Rect extends Shape {
    private final double width, height;

    Rect(double width, double height) {
        super("Rectangle");
        this.width = width;
        this.height = height;
    }

    @Override public double area() { return width * height; }
    @Override public double perimeter() { return 2 * (width + height); }
}

public class Shapes {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(2));
        shapes.add(new Rect(3, 4));
        for (Shape s : shapes) {
            System.out.println(s);    // dynamic binding picks each class's own area()
        }
    }
}
