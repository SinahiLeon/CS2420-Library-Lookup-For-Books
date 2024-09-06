package assign02;

import java.util.GregorianCalendar;

/**
 * This class extends Book and represents a library book that can be checked out
 * and returned by a patron of type generic. Along with inheriting from the Book
 * class, functionality was added to track the status of a book and its due
 * date.
 * 
 * @author Khanak Dhull and Sinahi Leon
 * @version September 5, 2024
 */

public class LibraryBookGeneric<Type> extends Book {

	private Type checkedOutByPatron;
	private GregorianCalendar dueDate;

	public LibraryBookGeneric(long isbn, String authorSurname, String authorOtherName, String title) {
		super(isbn, authorSurname, authorOtherName, title);
		this.checkedOutByPatron = null; // -1 means the book is not checked out
		this.dueDate = null;
	}

	public Type getPatron() {
		return this.checkedOutByPatron;
	}

	public GregorianCalendar getDueDate() {
		return this.dueDate;
	}

	public void checkingOutBook(Type patron, GregorianCalendar dueDate) {
		this.checkedOutByPatron = patron;
		this.dueDate = dueDate;
	}

	public void checkingInBook() {
		this.checkedOutByPatron = null;
		this.dueDate = null;
	}

	public boolean isThisBookCheckedOut() {
		return this.checkedOutByPatron != null; // this returns true if book is checked out
	}
}
