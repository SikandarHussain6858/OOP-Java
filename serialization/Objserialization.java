package serialization;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class Objserialization {
    public static void main(String[] args) {
        student s1 = new student(1, "John");

        try {
            FileOutputStream fileOut = new FileOutputStream("student.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);

            out.writeObject(s1);
            out.close();
            fileOut.close();

            System.out.println("Object has been serialized to student.ser");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
