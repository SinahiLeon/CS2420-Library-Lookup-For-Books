package assign02;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Scanner;

/**
 * This class represents a generic library than can manage books of various
 * types. This class ses LibraryBookGeneric objects to keep all book logistics
 * and information: such as checking in books, checking out books, looking books
 * up through their ISBN numbers or patron numbers, and we even sort through
 * books.
 * 
 * @author Khanak Dhull and Sinahi Leon
 * @param <Type> - The type is for identifying patrons
 */
public class LibraryGeneric<Type> {
	
	private ArrayList<LibraryBookGeneric<Type>> library;

	/**
	 * Creates an empty library.
	 */
	public LibraryGeneric() {
		this.library = new ArrayList<LibraryBookGeneric<Type>>();
	}

	/**
	 * Adds the book, with the given ISBN, author, and title information, to this
	 * library. Assumes there is no possibility of duplicate library books.
	 * 
	 * @param isbn            - ISBN of the book to be added
	 * @param authorSurname   - surname of the author of the book to be added
	 * @param authorOtherName - other name of the author of the book to be added
	 * @param title           - title of the book to be added
	 */
	public void add(long isbn, String authorSurname, String authorOtherName, String title) {
		this.library.add(new LibraryBookGeneric<Type>(isbn, authorSurname, authorOtherName, title));
	}

	/**
	 * Adds a list of library books to the library. Assumes there is no possibility
	 * of duplicate library books.
	 * 
	 * @param list - list of library books to be added
	 */
	public void addAll(ArrayList<LibraryBookGeneric<Type>> list) {
		this.library.addAll(list);
	}

	/**
	 * Adds the books specified by an input file to the library. Assumes the input
	 * files specifies one book per line with ISBN, author, and title separated by
	 * tabs, and the author surname before a comma.
	 * 
	 * If file does not exist or a formatting rule is violated, prints an error
	 * message and does not change the library.
	 * 
	 * @param filename - name of the file containing information for the books to be
	 *                 added
	 */
	public void addAll(String filename) {
		ArrayList<LibraryBookGeneric<Type>> toBeAdded = new ArrayList<LibraryBookGeneric<Type>>();

		try (Scanner fileIn = new Scanner(new File(filename))) {
			int lineNum = 1;

			while (fileIn.hasNextLine()) {
				String line = fileIn.nextLine();

				try (Scanner lineIn = new Scanner(line)) {
					lineIn.useDelimiter("\\t");

					if (!lineIn.hasNextLong())
						throw new ParseException("ISBN", lineNum);
					long isbn = lineIn.nextLong();

					if (!lineIn.hasNext())
						throw new ParseException("Author", lineNum);
					String author = lineIn.next();
					String[] authorNames = author.split(", ");
					if (authorNames.length != 2)
						throw new ParseException("Author", lineNum);

					if (!lineIn.hasNext())
						throw new ParseException("Title", lineNum);
					String title = lineIn.next();

					toBeAdded.add(new LibraryBookGeneric<Type>(isbn, authorNames[0], authorNames[1], title));

					lineNum++;
				} catch (ParseException e) {
					System.err.println(e.getLocalizedMessage() + " formatted incorrectly at line " + e.getErrorOffset()
							+ ". Nothing added to the library.");
					return;
				}
			}
		} catch (FileNotFoundException e) {
			System.err.println(e.getMessage() + " Nothing added to the library.");
			return;
		}

		this.library.addAll(toBeAdded);
	}

	/**
	 * Gets the id of the patron who has the library book with the specified ISBN
	 * checked out of the library. If there is no such patron, because no book with
	 * the specified ISBN is in the library or the library book is not checked out,
	 * returns -1.
	 * 
	 * @param isbn - ISBN of the book to be looked up
	 */
	public Type lookup(long isbn) {

		for (LibraryBookGeneric<Type> book : library) {
			if (book.getIsbn() == isbn) {
				return book.getPatron();
			}
		}

		return null;
	}

	/**
	 * Gets the list of library books checked out to the specified patron. If the
	 * patron does not exist or has no books checked out of the library, returns an
	 * empty list.
	 * 
	 * @param patron - id of patron whose list of checked out books is being
	 *               accessed
	 */
	public ArrayList<LibraryBookGeneric<Type>> lookup(Type patron) {

		ArrayList<LibraryBookGeneric<Type>> checkedOutBooks = new ArrayList<LibraryBookGeneric<Type>>();
		for (LibraryBookGeneric<Type> book : library) {
			if (book.getPatron() != null && book.getPatron().equals(patron)) {
				checkedOutBooks.add(book);
			}
		}

		return checkedOutBooks;
	}

	/**
	 * Checks out of the library the book with the specified ISBN, by setting the
	 * patron and due date. If no book with the specified ISBN is in the library,
	 * returns false. If the book with the specified ISBN is already checked out,
	 * returns false. Otherwise, returns true.
	 * 
	 * @param isbn    - ISBN of the library book to be checked out
	 * @param patron  - id of the patron who checking this book out of the library
	 * @param dueDate - date when this book is due to be returned to the library
	 * @param month   - month (as number) when this book is due to be returned to
	 *                the library
	 * @param day     - day when this book is due to be returned to the library
	 * @param year    - year when this book is due to be returned to the library
	 */
	public boolean checkOut(long isbn, Type patron, int month, int day, int year) {

		for (LibraryBookGeneric<Type> book : library) {
			if (book.getIsbn() == isbn) {
				if (book.isThisBookCheckedOut()) { // If book is already checked out, return false
					return false;
				} else {
					GregorianCalendar dueDate = new GregorianCalendar(year, month - 1, day); // Months start at January
																								// = 0
					book.checkingOutBook(patron, dueDate);
					return true;
				}

			}
		}

		return false; // Book was not found in library
	}

	/**
	 * Gives the book with the specified ISBN back to the library by setting the
	 * patron and due date to their default values. (I.e., returns the books, checks
	 * the books back into the library)
	 * 
	 * If no book with the specified ISBN is in the library, returns false. If the
	 * book with the specified ISBN is not checked out, returns false. Otherwise,
	 * returns true.
	 * 
	 * @param isbn - ISBN of the book to be given back to the library
	 */
	public boolean checkIn(long isbn) {

		for (LibraryBookGeneric<Type> book : library) {
			if (book.getIsbn() == isbn) {
				if (!book.isThisBookCheckedOut()) {
					return false; // Meaning the book is not checked out yet
				} else {
					book.checkingInBook();
					return true;
				}
			}
		}

		return false; // Book was not found in library
	}

	/**
	 * Gives all book checked out by the specified patron back to the library by
	 * setting the patron and due date to their default values. (I.e., returns all
	 * books, checks all books back into the library)
	 *
	 * If no library books are checked out by the patron, returns false; Otherwise,
	 * returns true.
	 * 
	 * @param patron - id of the patron returning all books to the library
	 */
	public boolean checkIn(Type patron) {
		boolean foundCheckedBook = false;
		for (LibraryBookGeneric<Type> book : library) {
			if (book.getPatron() != null && book.getPatron().equals(patron)) {
				book.checkingInBook();
				foundCheckedBook = true;

			}
		}

		return foundCheckedBook;
	}

	/**
	 * Performs a SELECTION SORT on a given list of library books.
	 * 
	 * 1. Finds the smallest item in the list. 2. Swaps the smallest item with the
	 * first item in the list. 3. Reconsiders the list to be the remaining unsorted
	 * portion (second item to Nth item) and repeats steps 1, 2, and 3.
	 *
	 * @param list - list of library books to be sorted
	 * @param cmp  - Comparator defining how to compare library books
	 */
	private static <InnerType> void sort(List<LibraryBookGeneric<InnerType>> list,
			Comparator<LibraryBookGeneric<InnerType>> cmp) {
		for (int i = 0; i < list.size() - 1; i++) {
			int j, minIndex;
			for (j = i + 1, minIndex = i; j < list.size(); j++)
				if (cmp.compare(list.get(j), list.get(minIndex)) < 0)
					minIndex = j;
			LibraryBookGeneric<InnerType> temp = list.get(i);
			list.set(i, list.get(minIndex));
			list.set(minIndex, temp);
		}
	}

	/**
	 * Gets a list of books in this library sorted by ISBN, smallest to largest. If
	 * the library is empty, returns an empty list.
	 * 
	 * @return list of all library books sorted by ISBN
	 */
	public List<LibraryBookGeneric<Type>> getListSortedByIsbn() {
		List<LibraryBookGeneric<Type>> libraryCopy = new ArrayList<LibraryBookGeneric<Type>>();
		libraryCopy.addAll(this.library);

		OrderByIsbn<Type> comparator = new OrderByIsbn<Type>();
		sort(libraryCopy, comparator);

		return libraryCopy;
	}

	/**
	 * Gets a list of books in this library sorted by author surname,
	 * lexicographically. For books with the same author surname, break ties using
	 * book titles. If the library is empty, returns an empty list.
	 * 
	 * @return list of all library books sorted by author surname
	 */
	public List<LibraryBookGeneric<Type>> getListSortedByAuthor() {
		List<LibraryBookGeneric<Type>> libraryCopy = new ArrayList<LibraryBookGeneric<Type>>();
		libraryCopy.addAll(this.library);

		OrderByAuthor<Type> comparator = new OrderByAuthor<Type>();
		sort(libraryCopy, comparator);
		return libraryCopy;

	}

	/**
	 * Gets the list of books in this library with a due date older than the input
	 * date. The list is sorted by date, oldest to most recent. If no library books
	 * are overdue, returns an empty list.
	 * 
	 * @param month - month (as number) for the input date
	 * @param day   - day for the input date
	 * @param year  - year for the input date
	 * @return list of all library books that are overdue, sorted by due date
	 */
	public List<LibraryBookGeneric<Type>> getOverdueList(int month, int day, int year) {
		GregorianCalendar inputDueDate = new GregorianCalendar(year, month - 1, day); // Months start at January
		List<LibraryBookGeneric<Type>> booksDue = new ArrayList<>();

		// Loop through library to find books with due date older than input date
		for (LibraryBookGeneric<Type> book : library) {
			if (book.isThisBookCheckedOut() && book.getDueDate().before(inputDueDate)) {
				booksDue.add(book);
			}
		}
		booksDue.sort(new OrderByDueDate<>());
		return booksDue;

	}

}
