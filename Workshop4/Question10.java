package workshop4;

import java.io.FileReader;
import java.io.FileNotFoundException;

public class Question10 {

    // method uses throws, so the caller must handle it
    static void openFile() throws FileNotFoundException {
        FileReader fr = new FileReader("nofile.txt");
    }

    public static void main(String[] args) {

        try {
            openFile();
        } catch (FileNotFoundException e) {
            System.out.println("main handled it: file not found");
        }
    }
}
