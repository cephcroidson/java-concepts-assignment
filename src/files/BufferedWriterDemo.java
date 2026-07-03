
package files;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWriterDemo {

    public static void main(String[] args) {

        try{

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter("notes.txt"));

            writer.write("Java is Object Oriented.");

            writer.newLine();

            writer.write("BufferedWriter is efficient.");

            writer.close();

            System.out.println("Data written successfully.");

        }catch(IOException e){

            System.out.println(e.getMessage());

        }

    }

}