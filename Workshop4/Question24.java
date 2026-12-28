package workshop4;

public class Question24 {

    public static void main(String[] args) {

        String[] data = {"10", "abc", "20", "x5", "30"};
        int sum = 0;

        for (int i = 0; i < data.length; i++) {
            try {
                int num = Integer.parseInt(data[i]);
                sum = sum + num;
            } catch (NumberFormatException e) {
                // program does not stop, it skips the bad value
                System.out.println("Skipping invalid value: " + data[i]);
            }
        }

        System.out.println("Sum of valid numbers: " + sum);
        System.out.println("Program finished normally");
    }
}
