
public class BorrowedBook {
	int id;
	String title;
	String author;
	String isbn;
	int pageCount;
	
	//Constructors ---------------------------------------
	//Default constructor
	public BorrowedBook () {
		id = 0;
		title = null;
		author = null;
		isbn = null;
		pageCount = 0;
	}
	
	public BorrowedBook (int id, String title, String author, String isbn, int pageCount) {
		this.id = id;
		this.title = title;
		this.author = author;
		this.isbn = isbn;
		this.pageCount = pageCount;
	}
	
	//Getter methods ---------------------------------------
	public int getId() {
		return id;
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public String getIsbn() {
		return isbn;
	}
	
	public int getPageCount() {
		return pageCount;
	}
	
	//Setter methods ---------------------------------------
	public void setId(int id) {
		this.id = id;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public void setAuthor(String author) {
		this.author = author;
	}
	
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	
	public void setPageCount(int pageCount) {
		this.pageCount = pageCount;
	}
		
	//Additional Methods ---------------------------------------
	public void printBookInfo() {
		System.out.println("Book Info");
		System.out.println("ID: " + id + "\n"
				+ "Title: " + title + "\n"
				+ "Author: " + author + "\n"
				+ "ISBN: " + isbn + "\n"
				+ "Page Count: " + pageCount + "\n");
	}
	
	
	
	
}
