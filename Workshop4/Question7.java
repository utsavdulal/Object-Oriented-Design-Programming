package workshop4;

public class Question7 {

    public static void main(String[] args) {

        try {
            int[] arr = new int[3];
            String s = null;

            int a = 10 / 0;
            arr[5] = 1;
            System.out.println(s.length());
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic problem");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index problem");
        } catch (NullPointerException e) {
            System.out.println("Null problem");
        } catch (Exception e) {
            System.out.println("Some other problem");
        }
    }
}
