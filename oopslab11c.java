import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class oopslab11c{
    public static void main(String[] args) {
        String filename = "notes.txt";
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("Hello Java Programming.\n");
            writer.write("File handling is essential for storing data permanently.\n");
            writer.write("This file contains multiple words and lines.");
            System.out.println("Data successfully written to " + filename);
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());
        }
        int wordCount = 0;
        boolean inWord = false;
        try (FileReader reader = new FileReader(filename)) {
            int ch;
            while ((ch = reader.read()) != -1) {
                char character = (char) ch;               
                if (Character.isWhitespace(character)) {
                    if (inWord) {
                        wordCount++;
                        inWord = false;
                    }
                } else {
                    inWord = true;
                }
            }
            if (inWord) {
                wordCount++;
            }
            System.out.println("Total number of words in '" + filename + "': " + wordCount);
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
    }
}