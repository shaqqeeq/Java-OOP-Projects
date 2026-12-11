public class PrintApp {
    public static void main(String[] args) {
        Printable[] items = {
            new Report("Monthly Sales", "Kamal"),
            new Report("Server Uptime", "Nimali"),
            new Invoice("INV-001", 15000.00),
            new Invoice("INV-002", 8250.50)
        };

        for (Printable item : items) {
            item.printDetails();
        }
    }
}
