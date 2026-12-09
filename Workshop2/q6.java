//[6] Access Parent Class Methods:
// Create a class Vehicle with a method start(). Create a class Car that extends Vehicle and overrides the start() method. In the Car class, use super.start() to call the parent class's start() method. Instantiate a Car object and call the start() method.

package workshop2;

public class q6 {

	static class Vehicle {
		public void start() {
			System.out.println("Vehicle started.");
		}
	}

	static class Car extends Vehicle {
		@Override
		public void start() {
			super.start();
			System.out.println("Car started.");
		}
	}

	public static void main(String[] args) {
		Car car = new Car();
		car.start();
	}

}
