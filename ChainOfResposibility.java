// Handler Interface
abstract class Handler {
    protected Handler nextHandler;

    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    abstract void handleRequest(int request);
}

// Concrete Handler 1
class LowHandler extends Handler {
    public void handleRequest(int request) {
        if(request >= 0 && request <= 10) {
            System.out.println("LowHandler handles request: " + request);
        } else if(nextHandler != null) {
            nextHandler.handleRequest(request);
        }
    }
}

// Concrete Handler 2
class MediumHandler extends Handler {
    public void handleRequest(int request) {
        if(request > 10 && request <= 20) {
            System.out.println("MediumHandler handles request: " + request);
        } else if(nextHandler != null) {
            nextHandler.handleRequest(request);
        }
    }
}

// Concrete Handler 3
class HighHandler extends Handler {
    public void handleRequest(int request) {
        if(request > 20) {
            System.out.println("HighHandler handles request: " + request);
        } else if(nextHandler != null) {
            nextHandler.handleRequest(request);
        }
    }
}

// Main Class (same as file name)
public class ChainOfResposibility {

    public static void main(String[] args) {

        // Handlers
        Handler low = new LowHandler();
        Handler medium = new MediumHandler();
        Handler high = new HighHandler();

        // Set Chain: Low -> Medium -> High
        low.setNextHandler(medium);
        medium.setNextHandler(high);

        // Requests
        int[] requests = {5, 14, 22, 8, 18};

        for(int request : requests) {
            low.handleRequest(request);
        }
    }
}