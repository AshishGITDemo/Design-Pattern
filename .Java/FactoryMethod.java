// Product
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

// Creator (Abstract Class)
abstract class ShapeFactory {

    // Factory Method
    abstract Shape createShape();

    // Business Method
    public void drawShape() {
        Shape s = createShape();
        s.draw();
    }
}

// Concrete Creator - Circle
class CircleFactory extends ShapeFactory {
    Shape createShape() {
        return new Circle();
    }
}

// Concrete Creator - Rectangle
class RectangleFactory extends ShapeFactory {
    Shape createShape() {
        return new Rectangle();
    }
}

// Main Class (same as file name)
public class FactoryMethod {

    public static void main(String[] args) {

        ShapeFactory factory1 = new CircleFactory();
        factory1.drawShape();

        ShapeFactory factory2 = new RectangleFactory();
        factory2.drawShape();
    }
}