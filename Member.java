package com.tka.library;

/*
 * Abstract Member Class
 *
 * This is the parent class for all library members.
 * StudentMember and TeacherMember will inherit from it.
 */
public abstract class Member {

	// Encapsulation
	private int memberId;
	private String name;
	private String phoneNumber;

	// Keeps track of how many books are currently issued
	private int issuedBooksCount;

	/*
	 * Parameterized Constructor
	 */
	public Member(int memberId, String name, String phoneNumber) {

		this.memberId = memberId;
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.issuedBooksCount = 0;
	}

	// Getter for Member ID
	public int getMemberId() {
		return memberId;
	}

	// Setter for Member ID
	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	// Getter for Name
	public String getName() {
		return name;
	}

	// Setter for Name
	public void setName(String name) {
		this.name = name;
	}

	// Getter for Phone Number
	public String getPhoneNumber() {
		return phoneNumber;
	}

	// Setter for Phone Number
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	// Getter for Issued Books Count
	public int getIssuedBooksCount() {
		return issuedBooksCount;
	}

	// Setter for Issued Books Count
	public void setIssuedBooksCount(int issuedBooksCount) {
		this.issuedBooksCount = issuedBooksCount;
	}

	/*
	 * Displays member details
	 */
	public void displayMember() {

		System.out.println("Member ID         : " + memberId);
		System.out.println("Name              : " + name);
		System.out.println("Phone Number      : " + phoneNumber);
		System.out.println("Issued Books      : " + issuedBooksCount);
	}

	/*
	 * Abstract Method
	 *
	 * StudentMember will return 2
	 * TeacherMember will return 5
	 *
	 * This demonstrates Method Overriding
	 * and Runtime Polymorphism.
	 */
	public abstract int getBorrowLimit();
}