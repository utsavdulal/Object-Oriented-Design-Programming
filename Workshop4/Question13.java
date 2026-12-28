package workshop4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Question13 {

    public static void main(String[] args) {

        // file is closed automatically at the end of try
        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
    }
}
