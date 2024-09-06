package assign02;

import java.util.Comparator;

/**
 * This class implements the Comparator interface to provide a custom comparison
 * for LibraryBookGeneric objects based on their due dates.
 * 
 * @author Khanak Dhull and Sinahi Leon
 */
public class OrderByDueDate<Type> implements Comparator<LibraryBookGeneric<Type>> {

	@Override
	public int compare(LibraryBookGeneric<Type> firstBook, LibraryBookGeneric<Type> secondBook) {
		int dueDateComparison = firstBook.getDueDate().compareTo(secondBook.getDueDate());
		return dueDateComparison;

	}
}
