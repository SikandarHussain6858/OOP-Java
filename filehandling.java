import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
// Removed incorrect import
import java.io.FileWriter;

public class filehandling {
    public static void main(String[] args) throws IOException {
        // Create a File object
        File file = new File("example.txt");
        BufferedWriter bw = new BufferedWriter(new FileWriter(file));
        bw.write("Rollno, Name, Marks");
        bw.newLine();
        bw.write("101,Ali,88");
        bw.newLine();
        bw.write("102,Ahmed,90");
        bw.close();
        // Check if the file exists
        if (file.exists()) {
            System.out.println("File created: " + file.getName());
            System.out.println("Absolute path: " + file.getAbsolutePath());
            System.out.println("Writable: " + file.canWrite());
            System.out.println("Readable: " + file.canRead());
            System.out.println("File size (bytes): " + file.length());
        } else {
            System.out.println("File does not exist.");
        }
    }
}

