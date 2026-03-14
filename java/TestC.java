interface TestI { void show(); }
class TestC implements TestI {
    public void show(){ System.out.println("Hello"); }
    public static void main(String[] args){
        TestI obj=new TestC();
        obj.show();
    }
}
