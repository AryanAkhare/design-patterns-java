// AbstractClass – defines template method and primitive operations
abstract class FileProcessor {

    // Template method – final so subclasses cannot override the skeleton
    public final void processFile() {
        openFile();     // invariant step
        readData();     // customizable by subclass
        processData();  // customizable by subclass
        writeData();    // can be default or overridden
        closeFile();    // invariant step
    }

    // Primitive operations – subclasses must implement
    protected abstract void readData();
    protected abstract void processData();

    // Hook operation – can be overridden if needed
    protected void writeData() {
        System.out.println("Writing data to file (default implementation)");
    }

    // Invariant operations – common steps
    protected void openFile() { System.out.println("Opening file"); }
    protected void closeFile() { System.out.println("Closing file"); }
}

// ConcreteClass – handles CSV files
class CSVProcessor extends FileProcessor {
    protected void readData() { System.out.println("Reading CSV data"); }
    protected void processData() { System.out.println("Processing CSV data"); }
}

// ConcreteClass – handles XML files
class XMLProcessor extends FileProcessor {
    protected void readData() { System.out.println("Reading XML data"); }
    protected void processData() { System.out.println("Processing XML data"); }

    // Overridden hook for custom behavior
    protected void writeData() { System.out.println("Writing XML data"); }
}

// Client – runs the template method
public class TemplateDemo2 {
    public static void main(String[] args) {
        FileProcessor csv = new CSVProcessor();
        csv.processFile(); // Executes template for CSV

        System.out.println();

        FileProcessor xml = new XMLProcessor();
        xml.processFile(); // Executes template for XML
    }
}
