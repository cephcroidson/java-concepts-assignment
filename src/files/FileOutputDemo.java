package files;

import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputDemo {

    public static void main(String[] args) {

        try{

            FileOutputStream output =
                    new FileOutputStream("student.txt");

            String text =
                    "Welcome to Java File Handling";

            output.write(text.getBytes());

            output.close();

            System.out.println("File written successfully.");

        }catch(IOException e){

            System.out.println(e.getMessage());

        }

    }

}
