package student;

public class Student {

    String name;
    int marks;

    public Student(String n, int m) {
        name = n;
        marks = m;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}