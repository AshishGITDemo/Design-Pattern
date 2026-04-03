// Product
class Computer {
    private String CPU;
    private String RAM;

    public void setCPU(String CPU) {
        this.CPU = CPU;
    }

    public void setRAM(String RAM) {
        this.RAM = RAM;
    }

    public void show() {
        System.out.println("CPU: " + CPU);
        System.out.println("RAM: " + RAM);
    }
}

// Builder
class ComputerBuilder {
    private Computer c = new Computer();

    public ComputerBuilder setCPU(String cpu) {
        c.setCPU(cpu);
        return this;
    }

    public ComputerBuilder setRAM(String ram) {
        c.setRAM(ram);
        return this;
    }

    public Computer build() {
        return c;
    }
}

// Main Class (same as file name)
public class Builder {

    public static void main(String[] args) {

        Computer comp = new ComputerBuilder()
                            .setCPU("i5")
                            .setRAM("8GB")
                            .build();

        comp.show();
    }
}