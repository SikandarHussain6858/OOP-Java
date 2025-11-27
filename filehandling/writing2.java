package filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class writing2 {
    public static void writetofile(String path,String text){
        try{
            FileWriter writer = new FileWriter(path);
            writer.write(text);
            System.out.println("Written Succesfully!");
        }catch(Exception e){
            System.out.println("Error Occured!");
            System.out.println(e.getMessage());
        }
    }
    public void readfromfile(String path,String text){
          try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            System.out.println("Contents of the file:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        writetofile("D:\\java\\filehandling\\writing.txt","Hello My name is sikandar");
        
    }


}

