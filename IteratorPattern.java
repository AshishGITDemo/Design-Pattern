interface IteratorInterface {
    boolean hasNext();
    Object next();
}

// Container Interface
interface Container {
    IteratorInterface getIterator();
}

// Concrete Container
class NameRepository implements Container {
    private String[] names = {"Alice", "Bob", "Charlie", "David"};

    public IteratorInterface getIterator() {
        return new NameIterator();
    }

    private class NameIterator implements IteratorInterface {
        int index;

        public boolean hasNext() {
            return index < names.length;
        }

        public Object next() {
            if (hasNext()) {
                return names[index++];
            }
            return null;
        }
    }
}

// Main Class (same as file name)
public class IteratorPattern {

    public static void main(String[] args) {

        NameRepository namesRepository = new NameRepository();

        IteratorInterface iterator = namesRepository.getIterator();
        while (iterator.hasNext()) {
            String name = (String) iterator.next();
            System.out.println("Name: " + name);
        }
    }
}
