package assign02;

import java.util.GregorianCalendar;

/**
 * This class represents a Library book with an isbn, the author surname and
 * their other name, and a title.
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
