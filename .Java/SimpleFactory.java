// Product Interface
interface Shape {
    void draw();
}

// Concrete Products
class Circle implements Shape {
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

class Rectangle implements Shape {
    public void draw() {
        System.out.println("Drawing Rectangle");
    }
}

// Simple Factory
class ShapeFactory {

    public static Shape getShape(String type) {

        if(type == null) {
            return null;
        }

        if(type.equalsIgnoreCase("circle")) {
            return new Circle();
        }
        else if(type.equalsIgnoreCase("rectangle")) {
            return new Rectangle();
        }

        return null;
    }
}

// Main Class (same as file name)
public class SimpleFactory {

    public static void main(String[] args) {

        Shape s1 = ShapeFactory.getShape("circle");
        s1.draw();

        Shape s2 = ShapeFactory.getShape("rectangle");
        s2.draw();
    }
}