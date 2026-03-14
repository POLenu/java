class Base { void display(){ System.out.println("Base"); } }
class ChildA extends Base { }
class ChildB extends Base { }
class hierarchicalinheritance {
    public static void main(String[] args){
        ChildA a=new ChildA();
        ChildB b=new ChildB();
        a.display();
        b.display();
    }
}
