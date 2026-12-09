//[2] Multilevel Inheritance:
// Create a class Person with a method displayInfo(). Create a class Employee that extends Person and adds a method displayRole(). Then, create a class Manager that extends Employee and adds a method displayDepartment(). Instantiate an object of the Manager class and call all three methods.

package workshop2;

public class q2 {

	static class Person {
		public void displayInfo() {
			System.out.println("I am a Person.");
		}
	}

	static class Employee extends Person {
		public void displayRole() {
			System.out.println("I am an Employee.");
		}
	}

	static class Manager extends Employee {
		public void displayDepartment() {
			System.out.println("I am a Manager of the IT department.");
		}
	}

	public static void main(String[] args) {
		Manager m = new Manager();
		m.displayInfo();
		m.displayRole();
		m.displayDepartment();
	}

}
