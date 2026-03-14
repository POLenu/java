import java.io.FileOutputStream;
import java.io.IOException;
 
public class sev7 {
    public static void main(String[] args) {
        String filename = "bytedata.txt";
        byte[] data = {72, 101, 108, 108, 111, 44, 32, 74, 97, 118, 97, 33};
        // 'H','e','l','l','o',',',' ','J','a','v','a','!'
 
        try (FileOutputStream fos = new FileOutputStream(filename)) {
            fos.write(data);
            System.out.println("Byte data written to " + filename);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
