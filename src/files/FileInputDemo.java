
package files;

import java.io.FileInputStream;
import java.io.IOException;

public class FileInputDemo {

    public static void main(String[] args) {

        try{

            FileInputStream input =
                    new FileInputStream("student.txt");

            int i;

            while((i=input.read())!=-1){

                System.out.print((char)i);

            }

            input.close();

        }catch(IOException e){

            System.out.println(e.getMessage());

        }

    }

}