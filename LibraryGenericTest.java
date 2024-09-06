package assign02;

import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

/**
 * This class contains some example tests for LibraryGeneric. Students are
 * expected to add additional tests to this class to thoroughly check the
 * correctness of LibraryGeneric.
 * 
 * @author Erin Parker, Khanak Dhull, and Sinahi Leon
 * @version August 20, 2024
 */
public class LibraryGenericTest {

	// library that uses names to identify patrons
	private LibraryGeneric<String> patronByNameLibrary;
	// library that uses phone numbers to identify patrons
	private LibraryGeneric<PhoneNumber> patronByPhoneLibrary;

	private LibraryGeneric<String> library;

	@BeforeEach
	void setUp() throws Exception {
		patronByNameLibrary = new LibraryGeneric<String>();
		patronByNameLibrary.add(9780374292799L, "Friedman", "Thomas L.", "The World is Flat");
		patronByNameLibrary.add(9780330351690L, "Krakauer", "Jon", "Into the Wild");
		patronByNameLibrary.add(9780446580342L, "Baldacci", "David", "Simple Genius");

		patronByPhoneLibrary = new LibraryGeneric<PhoneNumber>();
		patronByPhoneLibrary.add(9780374292799L, "Friedman", "Thomas L.", "The World is Flat");
		patronByPhoneLibrary.add(9780330351690L, "Krakauer", "Jon", "Into the Wild");
		patronByPhoneLibrary.add(9780446580342L, "Baldacci", "David", "Simple Genius");
	}

	@BeforeEach
	void setUpExtraTests() {
		library = new LibraryGeneric<>();
		library.add(1234567890123L, "Leon", "Sinahi", "Programming in Java");
		library.add(9876543210987L, "Dhull", "Khanak", "Coding in Python");
		library.add(4567891234567L, "Green", "John", "The Fault in Our Stars");
	}

	@Test
	public void testNameCheckOut() {
		String patron = "Unique Patron Name";
		assertTrue(patronByNameLibrary.checkOut(9780330351690L, patron, 10, 1, 2024));
		assertTrue(patronByNameLibrary.checkOut(9780374292799L, patron, 10, 1, 2024));
	}

	@Test
	public void testNameLookup() {
		String patron = "Unique Patron Name";
		patronByNameLibrary.checkOut(9780330351690L, patron, 10, 1, 2024);
		patronByNameLibrary.checkOut(9780374292799L, patron, 10, 1, 2024);
		ArrayList<LibraryBookGeneric<String>> booksCheckedOut = patronByNameLibrary
				.lookup(new String("Unique Patron Name"));

		assertNotNull(booksCheckedOut);
		assertEquals(2, booksCheckedOut.size());
		assertTrue(booksCheckedOut.contains(new Book(9780330351690L, "Krakauer", "Jon", "Into the Wild")));
		assertTrue(booksCheckedOut.contains(new Book(9780374292799L, "Friedman", "Thomas L.", "The World is Flat")));
		assertEquals(patron, booksCheckedOut.get(0).getPatron());
		assertEquals(patron, booksCheckedOut.get(1).getPatron());
	}

	@Test
	public void testNameCheckIn() {
		String patron = "Unique Patron Name";
		patronByNameLibrary.checkOut(9780330351690L, patron, 10, 1, 2024);
		patronByNameLibrary.checkOut(9780374292799L, patron, 10, 1, 2024);
		assertTrue(patronByNameLibrary.checkIn(new String("Unique Patron Name")));
	}

	@Test
	public void testPhoneCheckOut() {
		PhoneNumber patron = new PhoneNumber("801.555.1234");
		assertTrue(patronByPhoneLibrary.checkOut(9780330351690L, patron, 10, 1, 2024));
		assertTrue(patronByPhoneLibrary.checkOut(9780374292799L, patron, 10, 1, 2024));
	}

	@Test
	public void testPhoneLookup() {
		PhoneNumber patron = new PhoneNumber("801.555.1234");
		patronByPhoneLibrary.checkOut(9780330351690L, patron, 10, 1, 2024);
		patronByPhoneLibrary.checkOut(9780374292799L, patron, 10, 1, 2024);
		ArrayList<LibraryBookGeneric<PhoneNumber>> booksCheckedOut = patronByPhoneLibrary
				.lookup(new PhoneNumber("801.555.1234"));

		assertNotNull(booksCheckedOut);
		assertEquals(2, booksCheckedOut.size());
		assertTrue(booksCheckedOut.contains(new Book(9780330351690L, "Krakauer", "Jon", "Into the Wild")));
		assertTrue(booksCheckedOut.contains(new Book(9780374292799L, "Friedman", "Thomas L.", "The World is Flat")));
		assertEquals(patron, booksCheckedOut.get(0).getPatron());
		assertEquals(patron, booksCheckedOut.get(1).getPatron());
	}

	@Test
	public void testPhoneCheckIn() {
		PhoneNumber patron = new PhoneNumber("801.555.1234");
		patronByPhoneLibrary.checkOut(9780330351690L, patron, 10, 1, 2024);
		patronByPhoneLibrary.checkOut(9780374292799L, patron, 10, 1, 2024);
		assertTrue(patronByPhoneLibrary.checkIn(new PhoneNumber("801.555.1234")));
	}

	@Test
	public void testLookupByIsbnCheckedOut() {
		String patron = "Test Patron";
		patronByNameLibrary.checkOut(9780374292799L, patron, 10, 1, 2024);
		assertEquals(patron, patronByNameLibrary.lookup(9780374292799L));
	}

	@Test
	public void testLookupByIsbnNotCheckedOut() {
		assertNull(patronByNameLibrary.lookup(9780374292799L));
	}

	@Test
	public void testCheckOutAlreadyCheckedOutBook() {
		String patron1 = "Patron One";
		String patron2 = "Patron Two";
		patronByNameLibrary.checkOut(9780330351690L, patron1, 10, 1, 2024);
		assertFalse(patronByNameLibrary.checkOut(9780330351690L, patron2, 10, 1, 2024));
	}

	@Test
	public void testCheckInAllForPatron() {
		String patron = "Patron Name";
		patronByNameLibrary.checkOut(9780330351690L, patron, 10, 1, 2024);
		patronByNameLibrary.checkOut(9780374292799L, patron, 10, 1, 2024);
		assertTrue(patronByNameLibrary.checkIn(patron));
		assertNull(patronByNameLibrary.lookup(9780330351690L));
		assertNull(patronByNameLibrary.lookup(9780374292799L));
	}

//	 @BeforeEach
//	    void setUp1() {
//	        library = new LibraryGeneric<>();
//	        library.add(1234567890123L, "Doe", "John", "Java Programming");
//	        library.add(9876543210987L, "Smith", "Jane", "Advanced Java");
//	        library.add(4567891234567L, "Brown", "Charlie", "Data Structures");
//	    }

	@Test
	void testCheckOutBookNotInLibrary() {
		String patron = "Test Patron";
		assertFalse(library.checkOut(1111111111111L, patron, 10, 1, 2024),
				"Checking out a book not in the library should return false.");
	}

	@Test
	void testCheckInBookNotCheckedOut() {
		assertFalse(library.checkIn(1234567890123L), "Checking in a book that is not checked out should return false.");
	}

	@Test
	void testCheckInAlreadyCheckedInBook() {
		String patron = "Test Patron";
		library.checkOut(1234567890123L, patron, 10, 1, 2024);
		library.checkIn(1234567890123L);
		assertFalse(library.checkIn(1234567890123L),
				"Checking in a book that is already checked in should return false.");
	}

	@Test
	void testCheckOutBookAlreadyCheckedOut() {
		String patron1 = "Patron One";
		String patron2 = "Patron Two";
		library.checkOut(1234567890123L, patron1, 10, 1, 2024);
		assertFalse(library.checkOut(1234567890123L, patron2, 10, 1, 2024),
				"Checking out a book that is already checked out should return false.");
	}

	@Test
	void testGetListSortedByIsbn() {
		List<LibraryBookGeneric<String>> sortedBooks = library.getListSortedByIsbn();
		assertEquals(3, sortedBooks.size(), "The sorted list should contain 3 books.");
		assertEquals(1234567890123L, sortedBooks.get(0).getIsbn(),
				"The first book in the sorted list should have ISBN 1234567890123.");
		assertEquals(4567891234567L, sortedBooks.get(1).getIsbn(),
				"The second book in the sorted list should have ISBN 4567891234567.");
		assertEquals(9876543210987L, sortedBooks.get(2).getIsbn(),
				"The third book in the sorted list should have ISBN 9876543210987.");
	}

	@Test
	void testGetListSortedByAuthor() {
		List<LibraryBookGeneric<String>> sortedBooks = library.getListSortedByAuthor();
		assertEquals(3, sortedBooks.size(), "The sorted list should contain 3 books.");
		assertEquals("Dhull", sortedBooks.get(0).getAuthorSurname(),
				"The first book in the sorted list should be authored by Dhull.");
		assertEquals("Green", sortedBooks.get(1).getAuthorSurname(),
				"The second book in the sorted list should be authored by Green.");
		assertEquals("Leon", sortedBooks.get(2).getAuthorSurname(),
				"The third book in the sorted list should be authored by Leon.");
	}

	@Test
	void testGetOverdueList_noOverdueBooks() {
		List<LibraryBookGeneric<String>> overdueBooks = library.getOverdueList(1, 1, 2022); // Input date: January 1,
																							// 2022
		assertTrue(overdueBooks.isEmpty(), "The overdue list should be empty if no books are overdue.");
	}

	@Test
	void testGetOverdueList_allBooksOverdue() {
		library.checkOut(1234567890123L, "patron1", 6, 15, 2022); // Due date: June 15, 2022
		library.checkOut(9876543210987L, "patron2", 8, 20, 2022); // Due date: August 20, 2022
		library.checkOut(4567891234567L, "patron3", 12, 10, 2022); // Due date: December 10, 2022
		List<LibraryBookGeneric<String>> overdueBooks = library.getOverdueList(1, 1, 2023); // Input date: January 1,
																							// 2023
		assertEquals(3, overdueBooks.size(), "All books should be overdue.");
	}

}
