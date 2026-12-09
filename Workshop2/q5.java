//[5] Access Parent Class Constructor:
// Create a class Animal with a constructor that prints "Animal created". Create a subclass Dog that calls the Animal constructor using the super() keyword and adds a constructor to print "Dog created". Instantiate an object of Dog and observe the output.

package workshop2;

public class q5 {

	static class Animal {
		public Animal() {
			System.out.println("Animal created");
		}
	}

	static class Dog extends Animal {
		public Dog() {
			super();
			System.out.println("Dog created");
		}
	}

	public static void main(String[] args) {
		Dog dog = new Dog();
	}

}
