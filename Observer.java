import java.util.*;

// Subject Interface
interface Subject {
    void registerObserver(ObserverInterface o);
    void removeObserver(ObserverInterface o);
    void notifyObservers();
}

// Observer Interface
interface ObserverInterface {
    void update(String message);
}

// Concrete Subject
class MessagePublisher implements Subject {

    private List<ObserverInterface> observers = new ArrayList<>();
    private String message;

    public void registerObserver(ObserverInterface o) {
        observers.add(o);
    }

    public void removeObserver(ObserverInterface o) {
        observers.remove(o);
    }

    public void notifyObservers() {
        for(ObserverInterface o : observers) {
            o.update(message);
        }
    }

    public void setMessage(String message) {
        this.message = message;
        notifyObservers();
    }
}

// Concrete Observer
class MessageSubscriber implements ObserverInterface {

    private String name;

    public MessageSubscriber(String name) {
        this.name = name;
    }

    public void update(String message) {
        System.out.println(name + " received: " + message);
    }
}

// Main Class (same as file name)
public class Observer {

    public static void main(String[] args) {

        MessagePublisher publisher = new MessagePublisher();

        ObserverInterface alice = new MessageSubscriber("Alice");
        ObserverInterface bob = new MessageSubscriber("Bob");
        ObserverInterface charlie = new MessageSubscriber("Charlie");

        publisher.registerObserver(alice);
        publisher.registerObserver(bob);
        publisher.registerObserver(charlie);

        publisher.setMessage("Hello Subscribers!");  // notify all
        publisher.setMessage("New Message Available!");
    }
}