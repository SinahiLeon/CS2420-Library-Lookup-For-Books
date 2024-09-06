package assign02;

import java.util.GregorianCalendar;

/**
 * This class represents a library book that can be checked out and returned by
 * a patron. LibraryBook extends the Book class and adds to it to track the
 * status on if the book is checked out and when it is due.
 * 
 * @author Khanak Dhull and Sinahi Leon
 * @version September 3, 2024
 */
public class LibraryBook extends Book {

	private int checkedOutByPatron;

	private GregorianCalendar dueDate;

	public LibraryBook(long isbn, String authorSurname, String authorOtherName, String title) {
		super(isbn, authorSurname, authorOtherName, title);
		this.checkedOutByPatron = -1; // -1 means the book is not checked out
		this.dueDate = null; // there is no due date, since the book is not checked out

	}

	public int getPatron() {
		return this.checkedOutByPatron;
	}

	public GregorianCalendar getDueDate() {
		return this.dueDate;
	}

	public void checkingOutBook(int patron, GregorianCalendar dueDate) {
		this.checkedOutByPatron = patron;
		this.dueDate = dueDate;
	}

	public void checkingInBook() {
		this.checkedOutByPatron = -1;
		this.dueDate = null;
	}

	public boolean isThisBookCheckedOut() {
		return this.checkedOutByPatron != -1; // this returns true if book is checked out
	}
}
