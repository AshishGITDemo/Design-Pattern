// State Interface
interface State {
    void doAction(Context context);
}

// Concrete State - Start
class StartState implements State {
    public void doAction(Context context) {
        System.out.println("Player is in Start State");
        context.setState(this);
    }

    public String toString() {
        return "Start State";
    }
}

// Concrete State - Stop
class StopState implements State {
    public void doAction(Context context) {
        System.out.println("Player is in Stop State");
        context.setState(this);
    }

    public String toString() {
        return "Stop State";
    }
}

// Context
class Context {
    private State state;

    public Context() {
        state = null;
    }

    public void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return state;
    }
}

// Main Class (same as file name)
public class StatePattern {

    public static void main(String[] args) {

        Context context = new Context();

        StartState start = new StartState();
        start.doAction(context);
        System.out.println("Current State: " + context.getState());

        StopState stop = new StopState();
        stop.doAction(context);
        System.out.println("Current State: " + context.getState());
    }
}