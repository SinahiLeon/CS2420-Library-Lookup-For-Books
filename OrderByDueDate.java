package assign02;

import java.util.Comparator;


	public class OrderByDueDate<Type> implements Comparator<LibraryBookGeneric<Type>> {

		
		/**
		 * Compares two library books, using Due Date.
		 */
		
		@Override 
		public int compare(LibraryBookGeneric<Type> firstBook, LibraryBookGeneric<Type> secondBook) {
			int dueDateComparison = firstBook.getDueDate().compareTo(secondBook.getDueDate()); 
			return dueDateComparison; 
			
		}
}

