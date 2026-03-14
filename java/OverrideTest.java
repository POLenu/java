class Parent1 {
    void show(){ System.out.println("Parent"); }
}
class Child1 extends Parent1 {
    void show(){ System.out.println("Child"); }
}
class OverrideTest {
    public static void main(String[] args){
        Parent1 obj=new Child1();
        obj.show();
    }
}
