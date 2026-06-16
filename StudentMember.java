package com.tka.library;

/*
 * StudentMember Class
 *
 * Inherits all properties from Member class.
 * Student can borrow maximum 2 books.
 */
public class StudentMember extends Member {

	/*
	 * Constructor
	 * Calls Parent Constructor using super()
	 */
	public StudentMember(int memberId, String name, String phoneNumber) {
		super(memberId, name, phoneNumber);
	}

	/*
	 * Method Overriding
	 *
	 * Student borrowing limit = 2 books
	 */
	@Override
	public int getBorrowLimit() {
		return 2;
	}

	/*
	 * Optional display method
	 */
	@Override
	public void displayMember() {

		super.displayMember();

		System.out.println("Member Type       : Student");
		System.out.println("Borrow Limit      : " + getBorrowLimit());

		System.out.println("--------------------------------");
	}
}