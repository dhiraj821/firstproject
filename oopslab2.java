import java.io.FileWriter;
import java.io.IOException;
public class TaskC {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30};
        try {
            System.out.println("Accessing invalid array index:");
            System.out.println(arr[5]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(
                "ArrayIndexOutOfBoundsException: Invalid array index."
            );
        }
        try {
            System.out.println("\nPerforming division:");
            int result = arr[0] / 0;
            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println(
                "ArithmeticException: Cannot divide by zero."
            );
        }
        try {
            System.out.println("\nWriting to file...");
            FileWriter writer = new FileWriter("output.txt");
            writer.write("File processing system demonstration.");
            writer.close();
            System.out.println("Data written successfully.");
        }
        catch (IOException e) {
            System.out.println(
                "IOException: Error while writing to the file."
            );
        }
        finally {
            System.out.println("\nFile processing completed");
        }
    }
}