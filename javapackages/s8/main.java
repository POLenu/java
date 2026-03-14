import school.*;

public class main {

    public static void main(String[] args) {

        Teacher t1 = new Teacher("Mr. Smith", "Mathematics");
        Teacher t2 = new Teacher("Ms. Johnson", "Science");

        t1.display();
        t2.display();

        Student s1 = new Student("Alice", 10);
        Student s2 = new Student("Bob", 9);

        s1.display();
        s2.display();

    }

}