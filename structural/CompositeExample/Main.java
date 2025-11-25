package CompositeExample;
import java.util.ArrayList;
import java.util.List;
// Component
interface FileSystem {
    void show();
}

//Leaf
class LeafFile implements FileSystem{
    private String name;
    public LeafFile(String name){
        this.name=name;
    }
    public void show(){
        System.out.println("Name : "+name);
    }
}

//Composite
class Folder implements FileSystem{
    private String name;
    private List<FileSystem> items=new ArrayList<>();

    public Folder(String name){
        this.name=name;
    }
    public void add(FileSystem item){
        items.add(item);
    }
    public void show(){
        System.out.println("Folder "+name);
        for(FileSystem item:items){
            item.show();
        }
    }
}

//Client
public class Main{
    public static void main(String[] args) {
        LeafFile f1=new LeafFile("Resume.pdf");
        LeafFile f2=new LeafFile("Photo.png");

        Folder pFolder=new Folder("Personal");

        pFolder.add(f1);
        pFolder.add(f2);

        LeafFile projectFile=new LeafFile("Project.docs");


        Folder root=new Folder("Root");
        root.add(projectFile);
        root.add(pFolder);

        root.show();
    }
}

