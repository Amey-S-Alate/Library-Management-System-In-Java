package com.tka.library;

/*
 * Book Class
 *
 * This class represents a single book in the library.
 * It stores book information and provides methods
 * for issuing and returning books.
 */
public class Book {

	// Private variables for Encapsulation
	private int bookId;
	private String title;
	private String author;
	private int publicationYear;
	private boolean isAvailable;
	private int issuedToMemberId;

	/*
	 * Parameterized Constructor
	 * Used to initialize book details when object is created.
	 */
	public Book(int bookId, String title, String author, int publicationYear) {

		this.bookId = bookId;
		this.title = title;
		this.author = author;
		this.publicationYear = publicationYear;
		this.issuedToMemberId = -1;

		// New book is available by default
		this.isAvailable = true;
	}

	public int getIssuedToMemberId() {
		return issuedToMemberId;
	}

	public void setIssuedToMemberId(int issuedToMemberId) {
		this.issuedToMemberId = issuedToMemberId;
	}

	// Getter for Book ID
	public int getBookId() {
		return bookId;
	}

	// Setter for Book ID
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	// Getter for Title
	public String getTitle() {
		return title;
	}

	// Setter for Title
	public void setTitle(String title) {
		this.title = title;
	}

	// Getter for Author
	public String getAuthor() {
		return author;
	}

	// Setter for Author
	public void setAuthor(String author) {
		this.author = author;
	}

	// Getter for Publication Year
	public int getPublicationYear() {
		return publicationYear;
	}

	// Setter for Publication Year
	public void setPublicationYear(int publicationYear) {
		this.publicationYear = publicationYear;
	}

	// Getter for Availability Status
	public boolean isAvailable() {
		return isAvailable;
	}

	// Setter for Availability Status
	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	
	/*
	 * Displays complete book information
	 */
	public void displayBook() {

		System.out.println("Book ID          : " + bookId);
		System.out.println("Title            : " + title);
		System.out.println("Author           : " + author);
		System.out.println("Publication Year : " + publicationYear);
		System.out.println("Available        : " + isAvailable);

		System.out.println("--------------------------------");
	}

	/*
	 * Marks book as issued
	 */
	public void issueBook() {
		isAvailable = false;
	}

	/*
	 * Marks book as returned
	 */
	public void returnBook() {
		isAvailable = true;
	}
}