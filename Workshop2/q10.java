//[9] Basic Interface Implementation:
// Create an interface Runnable with a method run(). Create a class Car that implements Runnable and overrides the run() method to print "Car is running." Instantiate a Car object and call the run() method.

package workshop2;

public class q10 {
	interface Runnable {
		void run();
	}

	static class Car implements Runnable {
		@Override
		public void run() {
			System.out.println("Car is running.");
		}
	}

	public static void main(String[] args) {
		Car car = new Car();
		car.run();
	}

}
