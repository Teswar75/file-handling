import java.io.*;
import java.util.ArrayList;

public class StudentFileHandling {
    public static void main(String[] args) {
        try {
            // Step 1: Create ArrayList
            ArrayList<String> students = new ArrayList<>();

            // Step 2: Add student names
            students.add("Ram");
            students.add("Arun");
            students.add("Divya");
            students.add("Priya");

            // Step 3: Write to file using FileWriter
            FileWriter writer = new FileWriter("students.txt");

            for (String name : students) {
                writer.write(name + "\n");
            }

            writer.close();
            System.out.println("Data written to file successfully.\n");

            // Step 4: Read from file using FileReader
            FileReader reader = new FileReader("students.txt");
            int ch;

            System.out.println("Reading file content:");

            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error occurred: " + e.getMessage());
        }
    }
}