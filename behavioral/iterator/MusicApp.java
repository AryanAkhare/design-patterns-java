// Iterator interface
interface Iterator {
    boolean hasNext();
    Object next();
    Object currentItem();
}

// Aggregate interface
interface Aggregate {
    Iterator createIterator();
}

// ConcreteAggregate
class Playlist implements Aggregate {
    private String[] songs = {
        "Song A", "Song B", "Song C", "Song D"
    };

    @Override
    public Iterator createIterator() {
        return new PlaylistIterator(this);
    }

    public String getSong(int index) {
        if (index < songs.length) return songs[index];
        return null;
    }

    public int size() {
        return songs.length;
    }

    // ConcreteIterator
    private class PlaylistIterator implements Iterator {
        private Playlist playlist;
        private int index = 0;

        public PlaylistIterator(Playlist playlist) {
            this.playlist = playlist;
        }

        @Override
        public boolean hasNext() {
            return index < playlist.size();
        }

        @Override
        public Object next() {
            if (hasNext()) return playlist.getSong(index++);
            return null;
        }

        @Override
        public Object currentItem() {
            if (index == 0) return null;
            return playlist.getSong(index - 1);
        }
    }
}

// Client
public class MusicApp {
    public static void main(String[] args) {
        Aggregate playlist = new Playlist();
        Iterator iterator = playlist.createIterator();

        System.out.println("Playing Playlist:");
        while (iterator.hasNext()) {
            System.out.println("Now playing: " + iterator.next());
        }

        System.out.println("Last song played: " + iterator.currentItem());
    }
}
