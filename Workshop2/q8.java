//[8] Abstract Class with Concrete Methods:
// Create an abstract class Appliance with a concrete method turnOn() and an abstract method operate(). Create a subclass WashingMachine that implements the abstract method operate(). Instantiate the WashingMachine and call both turnOn() and operate() methods.

package workshop2;

public class q8 {

	static abstract class Appliance {
		public void turnOn() {
			System.out.println("Appliance is on.");
		}

		public abstract void operate();
	}

	static class WashingMachine extends Appliance {
		@Override
		public void operate() {
			System.out.println("Washing machine is washing clothes.");
		}
	}

	public static void main(String[] args) {
		WashingMachine wm = new WashingMachine();
		wm.turnOn();
		wm.operate();
	}

}
