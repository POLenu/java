import library.Book;

public class main {

    public static void main(String[] args) {

        Book b1 = new Book("Java Programming", "James Gosling");
        Book b2 = new Book("Design Patterns", "GoF");

        b1.display();
        b2.display();

        b1.issueBook();
        b1.issueBook();

        b1.returnBook();

        b1.display();

    }

}