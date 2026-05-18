import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class SI2026Lab2Test {

    @Test
    public void searchBookEveryStatementTest() {
        Library library = new Library();
        library.addBook(new Book("Zoki Poki", "Doktor Ofboli", "Robinzon Kruso"));
        assertThrows(IllegalArgumentException.class, () -> {
            library.searchBookByTitle("");
        });
        List<Book> found = library.searchBookByTitle("Zoki Poki");
        assertNotNull(found);
        assertEquals(1, found.size());
        List<Book> notFound = library.searchBookByTitle("Non Existing Book");
        assertNull(notFound);
    }
    @Test
    public void borrowBookEveryBranchTest() {
        Library library = new Library();
        Book book = new Book("Dzvonarot", "Kiro Gligorov", "horror");
        library.addBook(book);
        assertThrows(IllegalArgumentException.class, () -> {
            library.borrowBook("", "Kiro Gligorov");
        });
        library.borrowBook("Dzvonarot", "Kiro Gligorov");
        assertTrue(book.isBorrowed());
        assertThrows(RuntimeException.class, () -> {
            library.borrowBook("Dzvonarot", "Kiro Gligorov");
        });
        assertThrows(RuntimeException.class, () -> {
            library.borrowBook("Unknown Book", "Unknown Author");
        });
    }
    @Test
    public void borrowBookMultipleConditionTest() {
        Library library = new Library();
        assertThrows(IllegalArgumentException.class, () -> {
            library.borrowBook("", "Kiro Gligorov");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            library.borrowBook("Zoki Poki", "");
        });
        assertThrows(RuntimeException.class, () -> {
            library.borrowBook("Zoki Poki", "Kiro Gligorov");
        });
    }

    @Test
    public void searchBookMultipleConditionTest() {
        Library library = new Library();
        Book book1 = new Book("Madagaskar", "Kole Nedelkovski", "Thriller");
        Book book2 = new Book("Jumanji", "Gerald R Ford", "Fantasy");
        book2.setBorrowed(true);
        library.addBook(book1);
        library.addBook(book2);
        List<Book> res1 = library.searchBookByTitle("Madagaskar");
        assertNotNull(res1);
        List<Book> res2 = library.searchBookByTitle("Jumanji");
        assertNull(res2);
        List<Book> res3 = library.searchBookByTitle("Unknown Book");
        assertNull(res3);
    }
}