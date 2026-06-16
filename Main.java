package com.tka.library;

import java.util.Scanner;

/*
 * Main Class
 *
 * Entry point of the Library Management System.
 *
 * Concepts Covered:
 * 1. Scanner
 * 2. do-while loop
 * 3. switch-case
 * 4. Exception Handling
 * 5. Object Creation
 * 6. Menu Driven Program
 */

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Create Library Object
		Library library = new Library();

		int choice;

		do {

			System.out.println("\n========== LIBRARY MANAGEMENT SYSTEM ==========");

			System.out.println("1. Add Book");
			System.out.println("2. View Books");
			System.out.println("3. Register Student");
			System.out.println("4. Register Teacher");
			System.out.println("5. View Members");
			System.out.println("6. Issue Book");
			System.out.println("7. Return Book");
			System.out.println("8. Search Book By ID");
			System.out.println("9. Exit");

			System.out.print("Enter Choice : ");

			try {

				choice = sc.nextInt();

				switch (choice) {

				case 1:

					// Add Book

					System.out.print("Enter Book ID : ");
					int bookId = sc.nextInt();
					sc.nextLine();

					System.out.print("Enter Title : ");
					String title = sc.nextLine();

					System.out.print("Enter Author : ");
					String author = sc.nextLine();

					System.out.print("Enter Publication Year : ");
					int year = sc.nextInt();

					Book book = new Book(bookId, title, author, year);

					library.addBook(book);

					break;

				case 2:

					// View Books

					library.viewBooks();

					break;

				case 3:

					// Register Student

					System.out.print("Enter Member ID : ");
					int studentId = sc.nextInt();
					sc.nextLine();

					System.out.print("Enter Name : ");
					String studentName = sc.nextLine();

					System.out.print("Enter Phone Number : ");
					String studentPhone = sc.nextLine();

					StudentMember student = new StudentMember(
							studentId,
							studentName,
							studentPhone);

					library.registerMember(student);

					break;

				case 4:

					// Register Teacher

					System.out.print("Enter Member ID : ");
					int teacherId = sc.nextInt();
					sc.nextLine();

					System.out.print("Enter Name : ");
					String teacherName = sc.nextLine();

					System.out.print("Enter Phone Number : ");
					String teacherPhone = sc.nextLine();

					TeacherMember teacher = new TeacherMember(
							teacherId,
							teacherName,
							teacherPhone);

					library.registerMember(teacher);

					break;

				case 5:

					// View Members

					library.viewMembers();

					break;

				case 6:

					// Issue Book

					System.out.print("Enter Book ID : ");
					int issueBookId = sc.nextInt();

					System.out.print("Enter Member ID : ");
					int issueMemberId = sc.nextInt();

					library.issueBook(
							issueBookId,
							issueMemberId);

					break;

				case 7:

					// Return Book

					System.out.print("Enter Book ID : ");
					int returnBookId = sc.nextInt();

					library.returnBook(returnBookId);

					break;

				case 8:

					// Search Book By ID

					System.out.print("Enter Book ID : ");
					int searchBookId = sc.nextInt();

					library.displayBookById(searchBookId);

					break;

				case 9:

					System.out.println("Thank You");
					System.out.println("Exiting Program...");

					break;

				default:

					System.out.println("Invalid Choice");
				}

			} catch (Exception e) {

				System.out.println("Invalid Input");

				sc.nextLine();
				choice = 0;
			}

		} while (choice != 9);

		sc.close();
	}
}