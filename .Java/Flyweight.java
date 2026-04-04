import java.util.*;

// Flyweight Interface
interface Shape {
    void draw();
}

// Concrete Flyweight
class Circle implements Shape {
    private String color;

    public Circle(String color) {
        this.color = color;
    }

    public void draw() {
        System.out.println("Drawing Circle of color: " + color);
    }
}

// Flyweight Factory
class ShapeFactory {
    private static final Map<String, Shape> circleMap = new HashMap<>();

    public static Shape getCircle(String color) {
        Circle circle = (Circle) circleMap.get(color);

        if(circle == null) {
            circle = new Circle(color);
            circleMap.put(color, circle);
            System.out.println("Creating new Circle of color: " + color);
        }

        return circle;
    }
}

// Main Class (same as file name)
public class Flyweight {

    public static void main(String[] args) {

        Shape circle1 = ShapeFactory.getCircle("Red");
        circle1.draw();

        Shape circle2 = ShapeFactory.getCircle("Blue");
        circle2.draw();

        Shape circle3 = ShapeFactory.getCircle("Red");
        circle3.draw();

        // Check object reference
        System.out.println(circle1 == circle3); // true
    }
}
