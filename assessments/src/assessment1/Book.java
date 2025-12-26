package assessment1;

public class Book {

	String book_name;
	String author;
	int edision;
	int prise;

	Book() {
		this("Jeevitham");
	}

	Book(String book_name) {
		this("Tharun", 2);
		this.book_name = book_name;
	}

	Book(String author, int edision) {
		this("Tharun", 2, 250);
		this.author = author;
		this.edision = edision;
	}

	Book(String author, int edision, int prise) {
		this("jeevitham", "Tharun", 2, 250);
		this.author = author;
		this.edision = edision;
		this.edision = edision;
	}

	Book(String book_name, String author, int edision, int prise) {

		this.book_name = book_name;
		this.author = author;
		this.edision = edision;
		this.prise = prise;
	}

	void show() {
		System.out.println("Name of the book :" + book_name);
		System.out.println("Author of the book :" + author);
		System.out.println("edision of the Book :" + edision);
		System.out.println("the prise of the book :" + prise);
	}

	public static void main(String[] args) {

		Book B = new Book();
		B.show();
	}

}
