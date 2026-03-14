class A1 { void show(){ System.out.println("A1"); } }
class B1 extends A1 { }
class C1 extends B1 { }
class multilevelInheritance {
    public static void main(String[] args){
        C1 obj=new C1();
        obj.show();
    }
}
