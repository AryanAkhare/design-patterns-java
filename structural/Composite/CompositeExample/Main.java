// Component
interface FileSystem {
    void show();
}

// Leaf
class FileItem implements FileSystem {
    private String name;

    public FileItem(String name) {
        this.name = name;
    }

    public void show() {
        System.out.println("File: " + name);
    }
}

// Composite
class Folder implements FileSystem {
    private String name;
    private java.util.List<FileSystem> items = new java.util.ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void add(FileSystem item) {
        items.add(item);
    }

    public void show() {
        System.out.println("Folder: " + name);
        for (FileSystem item : items) {
            item.show();
        }
    }
}

// Client
public class Main {
    public static void main(String[] args) {
        FileItem f1 = new FileItem("Resume.pdf");
        FileItem f2 = new FileItem("Photo.png");

        Folder personalFolder = new Folder("Personal");
        personalFolder.add(f1);
        personalFolder.add(f2);

        FileItem projectFile = new FileItem("Project.docx");

        Folder root = new Folder("Root");
        root.add(personalFolder);
        root.add(projectFile);

        root.show();
    }
}
