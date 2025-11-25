import java.util.ArrayList;

// Memento: stores the note content
class NoteMemento {
    private String content;

    public NoteMemento(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return content;
    }
}

// Originator: the Note
class Note {
    private String content;

    public void write(String text) {
        content = text;
        System.out.println("Note: Writing \"" + content + "\"");
    }

    public NoteMemento save() {
        System.out.println("Note: Saving current content.");
        return new NoteMemento(content);
    }

    public void restore(NoteMemento memento) {
        content = memento.getContent();
        System.out.println("Note: Restored content -> \"" + content + "\"");
    }
}

// Caretaker: manages saved notes
class NoteKeeper {
    private ArrayList<NoteMemento> savedNotes = new ArrayList<>();

    public void addMemento(NoteMemento m) {
        savedNotes.add(m);
        System.out.println("NoteKeeper: Added Memento. Current list: " + savedNotes);
    }

    public NoteMemento getMemento() {
        if (savedNotes.isEmpty()) {
            System.out.println("NoteKeeper: No saved notes.");
            return null;
        }
        NoteMemento m = savedNotes.get(savedNotes.size() - 1);
        savedNotes.remove(savedNotes.size() - 1);
        System.out.println("NoteKeeper: Removed Memento. Remaining list: " + savedNotes);
        return m;
    }
}

// Demo
public class NoteDemo {
    public static void main(String[] args) {
        Note myNote = new Note();
        NoteKeeper keeper = new NoteKeeper();

        myNote.write("First version of note.");
        keeper.addMemento(myNote.save());

        myNote.write("Second version of note.");
        keeper.addMemento(myNote.save());

        myNote.write("Third version of note.");
        keeper.addMemento(myNote.save());

        // Restore last two saved notes
        myNote.restore(keeper.getMemento());
        myNote.restore(keeper.getMemento());
    }
}
