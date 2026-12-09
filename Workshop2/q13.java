//[12] Handling Default Method Conflicts:
// Create two interfaces A and B, both with a default method show(). Create a class C that implements both interfaces and resolves the conflict using super.

package workshop2;

public class q13 {

	interface A {
		default void show() {
			System.out.println("Show from A");
		}
	}

	interface B {
		default void show() {
			System.out.println("Show from B");
		}
	}

	static class C implements A, B {
		@Override
		public void show() {
			A.super.show();
			B.super.show();
		}
	}

	public static void main(String[] args) {
		C c = new C();
		c.show();
	}

}
