package workshop4;

public class Question4 {

    public static void main(String[] args) {

        // run the same try block 3 times with different cases
        for (int i = 1; i <= 3; i++) {
            try {
                if (i == 1) {
                    int a = 10 / 0;
                } else if (i == 2) {
                    int[] arr = new int[3];
                    arr[5] = 100;
                } else {
                    String s = null;
                    System.out.println(s.length());
                }
            } catch (ArithmeticException e) {
                System.out.println("Case " + i + ": ArithmeticException");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Case " + i + ": ArrayIndexOutOfBoundsException");
            } catch (NullPointerException e) {
                System.out.println("Case " + i + ": NullPointerException");
            }
        }
    }
}
