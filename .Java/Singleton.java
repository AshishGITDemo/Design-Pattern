// Singleton Class
class SingletonClass {

    // Step 1: static instance
    private static SingletonClass instance;

    // Step 2: private constructor
    private SingletonClass() {}

    // Step 3: public method to get instance
    public static SingletonClass getInstance() {
        if(instance == null) {
            instance = new SingletonClass();
        }
        return instance;
    }

    // Method
    public void show() {
        System.out.println("Singleton Instance Working");
    }
}

// Main Class (same as file name)
public class Singleton {

    public static void main(String[] args) {

        SingletonClass s1 = SingletonClass.getInstance();
        SingletonClass s2 = SingletonClass.getInstance();

        s1.show();

        // Check both objects are same
        System.out.println(s1 == s2);
    }
}