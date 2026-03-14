package school;

public class Student {

    private String name;
    private int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public void display() {
        System.out.println("Student: " + name + ", Grade: " + grade);
    }

}