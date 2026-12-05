
public class Book {
	int id;
	String title;
	String author;
	double isbn;
	int pageCount;
	
	//Default constructor
	public Book () {
		id = 0;
		title = null;
		author = null;
		isbn = 0;
		pageCount = 0;
	}
	
	public Book (int id, String title, String author, double isbn, int pageCount) {
		this.id = id;
		this.title = title;
		this.author = author;
		this.isbn = isbn;
		this.pageCount = pageCount;
	}	
	
	
}
