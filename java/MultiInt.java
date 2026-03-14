interface AInt { void show(); }
interface BInt { void display(); }
class MultiInt implements AInt,BInt {
    public void show(){ System.out.println("Interface A"); }
    public void display(){ System.out.println("Interface B"); }

    public static void main(String[] args) {
        MultiInt obj = new MultiInt();
        obj.show();
        obj.display();
    }
}