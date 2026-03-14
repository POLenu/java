interface Printable {
    void print(String document);
}
 
interface Scannable {
    void scan(String document);
}
 
class AllInOnePrinter implements Printable, Scannable {
    private String model;
 
    public AllInOnePrinter(String model) {
        this.model = model;
    }
 
    public void print(String document) {
        System.out.println(model + " printing: " + document);
    }
 
    public void scan(String document) {
        System.out.println(model + " scanning: " + document);
    }
}
 
public class s6 {
    public static void main(String[] args) {
        AllInOnePrinter printer = new AllInOnePrinter("HP LaserJet");
        printer.print("Resume.pdf");
        printer.scan("Invoice.pdf");
 
        Printable p = printer;
        p.print("Report.docx");
 
        Scannable s = printer;
        s.scan("Contract.pdf");
    }
}
