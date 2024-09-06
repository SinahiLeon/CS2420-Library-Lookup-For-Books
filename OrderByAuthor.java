package assign02;

import java.util.Comparator;

/**
 * This class implements the Comparator interface to make a custom comparison
 * for LibraryBookGeneric objects
 * 
 * @author Khanak Dhull and Sinahi Leon
 * 
 */
public class OrderByAuthor<Type> implements Comparator<LibraryBookGeneric<Type>> {

	@Override
	public int compare(LibraryBookGeneric<Type> firstBook, LibraryBookGeneric<Type> secondBook) {
		int lastNameComparison = firstBook.getAuthorSurname().compareTo(secondBook.getAuthorSurname());
		if (lastNameComparison == 0) { // If the last names are the same, compare titles
			return firstBook.getTitle().compareTo(secondBook.getTitle());
		}
		return lastNameComparison; // If last names are different, return this comparison

	}
}
