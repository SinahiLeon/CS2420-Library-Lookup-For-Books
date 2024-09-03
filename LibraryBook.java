package assign02;

/**
* This class represents a
*
* @author CS 2420 course staff and Khanak Dhull, Sinahi Leon
* @version August 29, 2024
*/
import java.util.GregorianCalendar;

public class LibraryBook extends Book {
	public int patron;
	public GregorianCalendar dueDate;

	public LibraryBook(long isbn, String authorSurname, String authorOtherName, String title) {
		super(isbn, authorSurname, authorOtherName, title);

		this.patron = -1;
		this.dueDate = null;
	}

	public int getPatron() {
		return patron;
	}

	public GregorianCalendar getdueDate() {
		return dueDate;
	}

	public void checkingOutBook(int patron, int month, int day, int year) {
		this.patron = patron;
		dueDate = new GregorianCalendar(month, day, year);

	}

	public void checkingInBook() {
		patron = -1;
		dueDate = null;
	}

}
