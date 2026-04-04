// Abstract Products
interface Button {
    void paint();
}

interface Checkbox {
    void paint();
}

// Concrete Products - Windows
class WindowsButton implements Button {
    public void paint() {
        System.out.println("Windows Button");
    }
}

class WindowsCheckbox implements Checkbox {
    public void paint() {
        System.out.println("Windows Checkbox");
    }
}

// Concrete Products - Mac
class MacButton implements Button {
    public void paint() {
        System.out.println("Mac Button");
    }
}

class MacCheckbox implements Checkbox {
    public void paint() {
        System.out.println("Mac Checkbox");
    }
}

// Abstract Factory
interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}

// Concrete Factory - Windows
class WindowsFactory implements GUIFactory {
    public Button createButton() {
        return new WindowsButton();
    }

    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}

// Concrete Factory - Mac
class MacFactory implements GUIFactory {
    public Button createButton() {
        return new MacButton();
    }

    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}

// Main Class (same as file name)
public class AbstractFactory {

    public static void main(String[] args) {

        GUIFactory factory;

        // Windows UI
        factory = new WindowsFactory();
        Button b1 = factory.createButton();
        Checkbox c1 = factory.createCheckbox();

        b1.paint();
        c1.paint();

        System.out.println();

        // Mac UI
        factory = new MacFactory();
        Button b2 = factory.createButton();
        Checkbox c2 = factory.createCheckbox();

        b2.paint();
        c2.paint();
    }
}
