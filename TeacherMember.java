package com.tka.library;

/*
 * TeacherMember Class
 *
 * Inherits all properties from Member class.
 * Teacher can borrow maximum 5 books.
 */
public class TeacherMember extends Member {

	/*
	 * Constructor
	 * Calls Parent Constructor using super()
	 */
	public TeacherMember(int memberId, String name, String phoneNumber) {
		super(memberId, name, phoneNumber);
	}

	/*
	 * Method Overriding
	 *
	 * Teacher borrowing limit = 5 books
	 */
	@Override
	public int getBorrowLimit() {
		return 5;
	}

	/*
	 * Optional display method
	 */
	@Override
	public void displayMember() {

		super.displayMember();

		System.out.println("Member Type       : Teacher");
		System.out.println("Borrow Limit      : " + getBorrowLimit());

		System.out.println("--------------------------------");
	}
}