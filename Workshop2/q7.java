//[7] Abstract Class with Abstract Method:
// Create an abstract class Shape with an abstract method area(). Create two subclasses Circle and Rectangle that implement the area() method. Instantiate objects of both subclasses and print their areas.

package workshop2;

public class q7 {

	static abstract class Shape {
		public abstract double area();
	}

	static class Circle extends Shape {
		double radius = 5;

		@Override
		public double area() {
			return 3.14 * radius * radius;
		}
	}

	static class Rectangle extends Shape {
		double length = 4;
		double width = 6;

		@Override
		public double area() {
			return length * width;
		}
	}

	public static void main(String[] args) {
		Circle circle = new Circle();
		Rectangle rectangle = new Rectangle();
		System.out.println("Area of Circle: " + circle.area());
		System.out.println("Area of Rectangle: " + rectangle.area());
	}

}
