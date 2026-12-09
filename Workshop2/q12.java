//[11] Using Interfaces:
// Create two interfaces Readable (with a method read()) and Writable (with a method write()). Create a class Book that implements both interfaces. Instantiate a Book object and call both methods.

package workshop2;

public class q12 {

	interface Readable {
		void read();
	}

	interface Writable {
		void write();
	}

	static class Book implements Readable, Writable {
		@Override
		public void read() {
			System.out.println("Book is being read.");
		}

		@Override
		public void write() {
			System.out.println("Book is being written.");
		}
	}

	public static void main(String[] args) {
		Book book = new Book();
		book.read();
		book.write();
	}

}
