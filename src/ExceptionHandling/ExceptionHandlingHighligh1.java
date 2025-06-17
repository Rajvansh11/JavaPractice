package ExceptionHandling;
import java.io.*;
/*
 * This class demonstrates some key principles of exception handling in Java:
 *
 * 1. Exceptions should be caught in the order of most specific to most general.
 *    In the example below, FileNotFoundException (a subclass of IOException)
 *    is caught before IOException. This is important because if the parent class
 *    (IOException) were caught first, the more specific catch block (for FileNotFoundException)
 *    would become unreachable, resulting in a compile-time error.
 *
 * 2. You should not attempt to assign a parent type exception object to a variable of a child type.
 *    because in Java, a reference variable of a child class
 *    cannot hold an instance of its parent class.
 */

public class ExceptionHandlingHighligh1 {
    public static void main(String[] args) {
        try {
            FileInputStream fis = new FileInputStream("non_existing_file.txt");//some file that does not exist
            int data;
            while ((data = fis.read()) != -1) {
                System.out.print((char) data);
            }
            fis.close();
            //...some other logic or code
        } catch (FileNotFoundException e) {
            System.out.println("Caught FileNotFoundException:");
            System.out.println("Message: " + e.getMessage());
        } catch (IOException e) {
            e.printStackTrace();
        }
        catch(Exception e)
        {
            System.out.println("some other exception encountered");
            e.printStackTrace();
        }
    }
}

