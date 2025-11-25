// Iterator interface – defines traversal operations
interface Iterator {
    boolean hasNext();
    Object next();
    Object currentItem();
}

// Aggregate interface – defines method to create an iterator
interface Aggregate {
    Iterator createIterator();
}

// ConcreteAggregate – implements Aggregate
class ChannelRepository implements Aggregate {
    private String[] channelNames = {"Sony Pal", "SAB TV", "History TV", "Discovery TV"};

    // Returns a new iterator for this collection
    @Override
    public Iterator createIterator() {
        return new ChannelIterator(this);
    }

    public String getChannel(int index) {
        if (index < channelNames.length) {
            return channelNames[index];
        }
        return null;
    }

    public int size() {
        return channelNames.length;
    }

    // ConcreteIterator – inner class implementing Iterator
    private class ChannelIterator implements Iterator {
        private ChannelRepository repository;
        private int index = 0;

        public ChannelIterator(ChannelRepository repo) {
            this.repository = repo;
        }

        @Override
        public boolean hasNext() {
            return index < repository.size();
        }

        @Override
        public Object next() {
            if (this.hasNext())
                return repository.getChannel(index++);
            return null;
        }

        @Override
        public Object currentItem() {
            if (index == 0) return null;
            return repository.getChannel(index - 1);
        }
    }
}

// Client
public class IteratorDemo {
    public static void main(String[] args) {
        Aggregate channels = new ChannelRepository();
        Iterator iterator = channels.createIterator();

        System.out.println("Channels List:");
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("Current item: " + iterator.currentItem());
    }
}
// Aggregate interface with createIterator().

// ConcreteAggregate (ChannelRepository) implements Aggregate.

// Iterator interface defines hasNext(), next(), and currentItem().

// ConcreteIterator is an inner class that knows the aggregate and keeps track of position.

// Client interacts only with Aggregate and Iterator interfaces.