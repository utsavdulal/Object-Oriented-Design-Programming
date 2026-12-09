//[1] Single Inheritance:
//Create two classes: Vehicle (with a method start()) and Car (which inherits from Vehicle). In the Car class, override the start() method to print "Car started." Create an object of the Car class and call the start() method.

package workshop2;

public class q1 {
	static class Vehicle {
		public void start() {
			System.out.println("Vehicle started.");
		}
	}

	static class Car extends Vehicle {
		@Override
		public void start() {
			System.out.println("Car started.");
		}
	}

	public static void main(String[] args) {
		Car car = new Car();
		car.start();
	}

}
