class A { void display(){ System.out.println("Class A"); } }
class B extends A { }
class singleInheritance {
    public static void main(String[] args){
        B obj=new B();
        obj.display();
    }
}
