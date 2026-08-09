import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

/**
 * Christopher Craig
 * August 9, 2026
 *
 * Program 2
 *
 * Creates data.file if it does not already exist, then writes ten randomly
 * generated integers to it, appending to any existing content. Each number
 * is separated by a space. The file is closed, reopened, and its contents
 * are read back in and displayed to the console.
 */
public class RandomNumberFile {

    public static void main(String[] args) {

        String fileName = "data.file";
        File dataFile = new File(fileName);

        try {
            if (!dataFile.exists()) {
                dataFile.createNewFile();
                System.out.println(fileName + " did not exist, so it was created.");
            } else {
                System.out.println(fileName + " already exists, appending new numbers.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred while creating the file.");
            e.printStackTrace();
            return;
        }

        // Write ten random numbers to the file, appended, space separated
        Random random = new Random();
        try (FileWriter writer = new FileWriter(dataFile, true)) {
            for (int i = 0; i < 10; i++) {
                int number = random.nextInt(1000);
                writer.write(number + " ");
            }
            writer.write(System.lineSeparator());
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
            return;
        }
        // try-with-resources closes the FileWriter automatically here

        // Reopen the file and read the data back in
        System.out.println("\nContents of " + fileName + ":");
        try (BufferedReader reader = new BufferedReader(new FileReader(dataFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }
}
