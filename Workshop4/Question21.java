package workshop4;

import java.io.FileReader;
import java.io.IOException;

public class Question21 {

    public static void main(String[] args) {

        FileReader fr = null;

        try {
            fr = new FileReader("data.txt");
            int ch = fr.read();
            System.out.println("First character: " + (char) ch);
        } catch (IOException e) {
            System.out.println("File problem: " + e.getMessage());
        } finally {
            // close the file in finally
            try {
                if (fr != null) {
                    fr.close();
                    System.out.println("File closed");
                }
            } catch (IOException e) {
                System.out.println("Could not close file");
            }
        }
    }
}
