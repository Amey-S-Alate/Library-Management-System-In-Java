package com.tka.library;

/*
 * Library Class
 *
 * This class manages:
 * 1. Books
 * 2. Members
 * 3. Issue Book
 * 4. Return Book
 * 5. Search Book
 */

public class Library {

	// Array to store books
	private Book[] books;

	// Array to store members
	private Member[] members;

	// Counters to track current records
	private int bookCount;
	private int memberCount;

	/*
	 * Constructor
	 */
	public Library() {

		books = new Book[100];
		members = new Member[100];

		bookCount = 0;
		memberCount = 0;
	}

	/*
	 * Add New Book
	 */
	public void addBook(Book book) {

		if (bookCount < books.length) {

			books[bookCount] = book;
			bookCount++;

			System.out.println("Book Added Successfully");

		} else {

			System.out.println("Library Book Storage Full");
		}
	}

	/*
	 * Display All Books
	 */
	public void viewBooks() {

		if (bookCount == 0) {

			System.out.println("No Books Available");
			return;
		}

		for (int i = 0; i < bookCount; i++) {

			books[i].displayBook();
		}
	}

	/*
	 * Register Member
	 *
	 * Polymorphism:
	 * This method accepts both
	 * StudentMember and TeacherMember objects.
	 */
	public void registerMember(Member member) {

		if (memberCount < members.length) {

			members[memberCount] = member;
			memberCount++;

			System.out.println("Member Registered Successfully");

		} else {

			System.out.println("Member Storage Full");
		}
	}

	/*
	 * View All Members
	 */
	public void viewMembers() {

		if (memberCount == 0) {

			System.out.println("No Members Found");
			return;
		}

		for (int i = 0; i < memberCount; i++) {

			members[i].displayMember();
		}
	}

	/*
	 * Search Book By ID
	 */
	public Book searchBookById(int bookId) {

		for (int i = 0; i < bookCount; i++) {

			if (books[i].getBookId() == bookId) {

				return books[i];
			}
		}

		return null;
	}

	/*
	 * Search Member By ID
	 */
	public Member searchMemberById(int memberId) {

		for (int i = 0; i < memberCount; i++) {

			if (members[i].getMemberId() == memberId) {

				return members[i];
			}
		}

		return null;
	}

	/*
	 * Issue Book
	 */
	public void issueBook(int bookId, int memberId) {

		Book book = searchBookById(bookId);
		Member member = searchMemberById(memberId);

		if (book == null) {

			System.out.println("Book Not Found");
			return;
		}

		if (member == null) {

			System.out.println("Member Not Found");
			return;
		}

		if (!book.isAvailable()) {

			System.out.println("Book Already Issued");
			return;
		}

		/*
		 * Dynamic Dispatch happens here.
		 * StudentMember returns 2.
		 * TeacherMember returns 5.
		 */
		if (member.getIssuedBooksCount() >= member.getBorrowLimit()) {

			System.out.println("Borrow Limit Reached");
			return;
		}

		book.issueBook();

		book.setIssuedToMemberId(memberId);

		member.setIssuedBooksCount(
				member.getIssuedBooksCount() + 1);

		System.out.println("Book Issued Successfully");
	}

	/*
	 * Return Book
	 */
	public void returnBook(int bookId) {

		Book book = searchBookById(bookId);

		if (book == null) {

			System.out.println("Book Not Found");
			return;
		}

		if (book.isAvailable()) {

			System.out.println("Book Already Available");
			return;
		}

		int memberId = book.getIssuedToMemberId();

		Member member = searchMemberById(memberId);

		if (member != null) {

			member.setIssuedBooksCount(
					member.getIssuedBooksCount() - 1);
		}

		book.returnBook();

		book.setIssuedToMemberId(-1);

		System.out.println("Book Returned Successfully");
	}

	/*
	 * Display Book By ID
	 */
	public void displayBookById(int bookId) {

		Book book = searchBookById(bookId);

		if (book != null) {

			book.displayBook();

		} else {

			System.out.println("Book Not Found");
		}
	}
}