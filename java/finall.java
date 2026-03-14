final class heloo{
    final int a = 89;
    // Final Method: Cannot be overridden by subclasses
    final void display(){
        System.out.println(a);
    }
}
public class finall {
    public static void main(String[] args) {
        heloo obj = new heloo();
        obj.display(); 
        
        //obj.a = 200; error here 
    }
}