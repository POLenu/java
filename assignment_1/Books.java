public class Books {
    public static void main(String[] args) {

        Book b0 = new Book();                          
        Book b1 = new Book("Dune", "Frank Herbert", 599.0, 1965);
        Book b2 = new Book("1984", "George Orwell");

        b0.displayDetails();
        b1.displayDetails();
        b2.displayDetails();

        // Alternate: objects could be stored in an array & looped
    }
}


class Book {
    String ttl;   // title
    String aut;   // author
    double pr;    // price
    int yr;       // yearPublished

    // Default constructor
    Book() {
        ttl = "NA";
        aut = "Unknown";
        pr = 0.0;
        yr = 0;
        // Alternate: could chain using this("NA","Unknown",0.0,0)
    }

    // Fully parameterized constructor
    Book(String t, String a, double p, int y) {
        ttl = t;
        aut = a;
        pr = p;
        yr = y;
    }

    // Partial parameterized constructor
    Book(String t, String a) {
        ttl = t;
        aut = a;
        pr = -1;      // intentional marker value
        yr = -1;
        // Alternate: constructor chaining using this(t,a,-1,-1)
    }

    void displayDetails() {
        System.out.println(
            "Title: " + ttl +
            " | Author: " + aut +
            " | Price: " + pr +
            " | Year: " + yr
        );
        // Alternate: could override toString()
    }
}
