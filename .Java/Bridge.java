// Implementor Interface
interface Device {
    void on();
    void off();
}

// Concrete Implementor - TV
class TV implements Device {
    public void on() {
        System.out.println("TV is ON");
    }
    public void off() {
        System.out.println("TV is OFF");
    }
}

// Concrete Implementor - Radio
class Radio implements Device {
    public void on() {
        System.out.println("Radio is ON");
    }
    public void off() {
        System.out.println("Radio is OFF");
    }
}

// Abstraction
abstract class RemoteControl {
    protected Device device;

    public RemoteControl(Device device) {
        this.device = device;
    }

    abstract void pressOn();
    abstract void pressOff();
}

// Refined Abstraction
class BasicRemote extends RemoteControl {

    public BasicRemote(Device device) {
        super(device);
    }

    void pressOn() {
        device.on();
    }

    void pressOff() {
        device.off();
    }
}

// Main Class (same as file name)
public class Bridge {

    public static void main(String[] args) {

        RemoteControl remote1 = new BasicRemote(new TV());
        remote1.pressOn();
        remote1.pressOff();

        System.out.println();

        RemoteControl remote2 = new BasicRemote(new Radio());
        remote2.pressOn();
        remote2.pressOff();
    }
}