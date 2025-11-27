package filehandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;

public class writing {
    public static void main(String[] args) {
        try {
            File file = new File("D:\\java\\filehandling\\writing.txt");
            FileWriter fw = new FileWriter(file,true);
            // if we write number in write method it will write unicode value of respective number
            fw.write(68);

            // this is the method to wirte an array to file
            char[] chars = {'A','L','A','P'};
            fw.write(chars,0,4);

            // if we want to write a string to file we can directly write string in inverted comas
            fw.write("Hello World");
            fw.close();
            System.out.println("written successfully!");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            System.out.println("Failed to write to file");
        }
    }
    
}
