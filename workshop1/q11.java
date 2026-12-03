package workshop1;

public class q11 {

    public static class Book {
        private String title;
        private String author;
        private int year;

        public Book(String title, String author, int year) {
            this.title = title;
            this.author = author;
            this.year = year;
        }

        @Override
        public String toString() {
            return "\"" + title + "\" by " + author + " (" + year + ")";
        }
    }

    public static void main(String[] args) {
        Book book = new Book("The Alchemist", "Paulo Coelho", 1988);
        System.out.println(book);
    }
}
