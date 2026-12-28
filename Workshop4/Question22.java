package workshop4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Question22 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file name: ");
        String name = sc.nextLine();

        try {
            Scanner fileReader = new Scanner(new File(name));
            while (fileReader.hasNextLine()) {
                System.out.println(fileReader.nextLine());
            }
            fileReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + name);
        }
    }
}
