// Printer only uses a Document while printing, it doesn't keep a reference to it
public class Printer {

    public void printDocument(Document doc) {
        System.out.println("Printing document: " + doc.getTitle());
        doc.displayDocument();
    }
}
