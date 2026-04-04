// Subsystem 1
class CPU {
    void start() {
        System.out.println("CPU started");
    }
}

// Subsystem 2
class Memory {
    void load() {
        System.out.println("Memory loaded");
    }
}

// Subsystem 3
class HardDrive {
    void read() {
        System.out.println("Hard Drive reading");
    }
}

// Facade Class
class ComputerFacade {

    private CPU cpu;
    private Memory memory;
    private HardDrive hardDrive;

    public ComputerFacade() {
        cpu = new CPU();
        memory = new Memory();
        hardDrive = new HardDrive();
    }

    public void startComputer() {
        cpu.start();
        memory.load();
        hardDrive.read();
        System.out.println("Computer Started Successfully");
    }
}

// Main Class (same as file name)
public class Facade {

    public static void main(String[] args) {

        ComputerFacade computer = new ComputerFacade();
        computer.startComputer();
    }
}
