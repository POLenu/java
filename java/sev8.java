import java.io.FileOutputStream;
import java.io.IOException;
 
public class sev8 {
    public static void main(String[] args) {
        String filename = "stringdata.txt";
        String content = "Hello, Java File I/O!\n" +
                         "This is a demo program.\n" +
                         "Written using FileOutputStream.";
 
        try (FileOutputStream fos = new FileOutputStream(filename)) {
            byte[] bytes = content.getBytes();
            fos.write(bytes);
            System.out.println("String data written to " + filename);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
