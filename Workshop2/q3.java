//[3] Hierarchical Inheritance:
// Create a class Animal with a method sound(). Create two classes Dog and Cat that extend Animal and override the sound() method to print "Bark" and "Meow," respectively. Instantiate objects of both classes and call their sound() methods.

package workshop2;

public class q3 {

	static class Animal {
		public void sound() {
			System.out.println("Animal makes a sound.");
		}
	}

	static class Dog extends Animal {
		@Override
		public void sound() {
			System.out.println("Bark");
		}
	}

	static class Cat extends Animal {
		@Override
		public void sound() {
			System.out.println("Meow");
		}
	}

	public static void main(String[] args) {
		Dog dog = new Dog();
		Cat cat = new Cat();
		dog.sound();
		cat.sound();
	}

}
