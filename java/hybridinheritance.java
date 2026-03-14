interface X { void show(); }
class Y { void display(){ System.out.println("Class Y"); } }
class Z extends Y implements X {
    public void show(){ System.out.println("Interface method"); }
}
class hybridinheritance {
    public static void main(String[] args){
        Z obj=new Z();
        obj.display();
        obj.show();
    }
}
