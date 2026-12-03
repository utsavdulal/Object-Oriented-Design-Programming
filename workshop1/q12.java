package workshop1;

public class q12 {

    public static class Rectangle {
        private double width;
        private double height;

        // Constructor
        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        // Overriding toString() method
        @Override
        public String toString() {
            return "Rectangle [width=" + width + ", height=" + height + "]";
        }
    }

    public static void main(String[] args) {
        Rectangle rect = new Rectangle(5.0, 3.5);
        System.out.println(rect);
    }
}
