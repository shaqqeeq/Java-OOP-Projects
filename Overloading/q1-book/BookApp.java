public class BookApp {
    public static void main(String[] args) {
        Book b1 = new Book("Clean Code", "Robert C. Martin");
        Book b2 = new Book("Effective Java", "Joshua Bloch", "978-0134685991");
        Book b3 = new Book("Head First Java", "Kathy Sierra", "978-0596009205", 45.50);

        System.out.println(b1.getBookDetails());
        System.out.println(b2.getBookDetails());
        System.out.println(b3.getBookDetails());

        System.out.println();
        System.out.println(b3.getBookDetails("978-0596009205"));
        System.out.println(b3.getBookDetails("000-0000000000"));
    }
}
