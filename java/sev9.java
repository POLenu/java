import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
 
public class sev9 {
    public static void main(String[] args) {
        String filename = "sample.txt";
 
        // Step 1: Create and write to file
        String content = "Hello, Java!\n" +
                         "This file was created using FileOutputStream.\n" +
                         "Now reading with FileInputStream.";
        try (FileOutputStream fos = new FileOutputStream(filename)) {
            fos.write(content.getBytes());
            System.out.println("File created: " + filename);
        } catch (IOException e) {
            System.out.println("Write Error: " + e.getMessage());
        }
 
        // Step 2: Read from file
        System.out.println("\n--- File Contents ---");
        try (FileInputStream fis = new FileInputStream(filename)) {
            int byteData;
            while ((byteData = fis.read()) != -1) {
                System.out.print((char) byteData);
            }
        } catch (IOException e) {
            System.out.println("Read Error: " + e.getMessage());
        }
    }
}
