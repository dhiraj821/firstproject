import java.io.*;
import java.util.Scanner;
public class oopslab13a {
    static final int NAME_SIZE = 20;
    static final int RECORD_SIZE = 52;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            DataOutputStream out =
                new DataOutputStream(
                    new BufferedOutputStream(
                        new FileOutputStream("students.dat")));
            for (int i = 1; i <= 3; i++) {
                System.out.println("Enter Student " + i + " Details:");
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Age: ");
                int age = sc.nextInt();
                System.out.print("Percentage: ");
                double percentage = sc.nextDouble();
                sc.nextLine();
                for (int j = 0; j < NAME_SIZE; j++) {
                    char ch = j < name.length()
                            ? name.charAt(j) : ' ';
                    out.writeChar(ch);
                }
                out.writeInt(age);
                out.writeDouble(percentage);
            }
            out.close();
            System.out.println("\nRecords saved successfully.");
            RandomAccessFile raf =
                new RandomAccessFile("students.dat", "r");
            raf.seek(RECORD_SIZE);
            raf.skipBytes(NAME_SIZE * 2 + 4);
            double percentage = raf.readDouble();
            System.out.println("\nSecond Student Percentage: "
                               + percentage);
            raf.close();
            DataInputStream in =
                new DataInputStream(
                    new BufferedInputStream(
                        new FileInputStream("students.dat")));
            System.out.println("\nAll Student Records:");
            for (int i = 1; i <= 3; i++) {
                String name = "";
                for (int j = 0; j < NAME_SIZE; j++) {
                    name += in.readChar();
                }
                int age = in.readInt();
                double per = in.readDouble();
                System.out.println("\nStudent " + i);
                System.out.println("Name: " + name.trim());
                System.out.println("Age: " + age);
                System.out.println("Percentage: " + per);
            }
            in.close();
        }
        catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
        sc.close();
    }
}