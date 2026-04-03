// Prototype Interface
interface Shape extends Cloneable {
    Shape clone();
    void draw();
}

// Concrete Prototype - Circle
class Circle implements Shape {
    private String color;

    public Circle(String color) {
        this.color = color;
    }

    public Shape clone() {
        return new Circle(this.color); // cloning
    }

    public void draw() {
        System.out.println("Circle Color: " + color);
    }
}

// Main Class (same as file name)
public class Prototype {

    public static void main(String[] args) {

        // Original Object
        Shape s1 = new Circle("Red");
        s1.draw();

        // Cloned Object
        Shape s2 = s1.clone();
        s2.draw();
    }
}
