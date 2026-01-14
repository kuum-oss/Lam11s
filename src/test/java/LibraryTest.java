import dao.GenericDao;
import entity.Author;
import entity.Book;
import entity.LibraryCard;
import entity.Reader;
import util.HibernateUtil;
import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {

    @BeforeEach
    public void setup() {
        // Clear database or re-init if needed
    }

    @AfterAll
    public static void tearDown() {
        HibernateUtil.shutdown();
    }

    @Test
    public void testOneToManyRelation() {
        GenericDao<Author> authorDao = new GenericDao<>(Author.class);
        
        Author author = new Author("Taras Shevchenko");
        Book book1 = new Book("Kobzar");
        Book book2 = new Book("Haidamaky");
        
        author.addBook(book1);
        author.addBook(book2);
        
        author = authorDao.save(author);
        
        Author savedAuthor = authorDao.findById(author.getId());
        assertNotNull(savedAuthor);
        assertEquals(2, savedAuthor.getBooks().size());
        assertEquals("Taras Shevchenko", savedAuthor.getBooks().get(0).getAuthor().getName());
    }

    @Test
    public void testOneToOneRelation() {
        GenericDao<Reader> readerDao = new GenericDao<>(Reader.class);
        
        long timestamp = System.currentTimeMillis();
        Reader reader = new Reader("Ivan Ivanov " + timestamp);
        LibraryCard card = new LibraryCard("BC-Test-" + timestamp);
        
        reader.setLibraryCard(card);
        
        reader = readerDao.save(reader);
        
        Reader savedReader = readerDao.findById(reader.getId());
        assertNotNull(savedReader);
        assertNotNull(savedReader.getLibraryCard());
        assertEquals("BC-Test-" + timestamp, savedReader.getLibraryCard().getCardNumber());
        assertEquals(savedReader.getName(), savedReader.getLibraryCard().getReader().getName());
    }

    @Test
    public void testManyToManyRelation() {
        GenericDao<Reader> readerDao = new GenericDao<>(Reader.class);
        GenericDao<Book> bookDao = new GenericDao<>(Book.class);
        GenericDao<Author> authorDao = new GenericDao<>(Author.class);

        Author author = new Author("Author X");
        author = authorDao.save(author);

        Book book1 = new Book("Book 1");
        book1.setAuthor(author);
        Book book2 = new Book("Book 2");
        book2.setAuthor(author);
        
        book1 = bookDao.save(book1);
        book2 = bookDao.save(book2);
        
        Reader reader1 = new Reader("Reader 1");
        reader1.addBook(book1);
        reader1.addBook(book2);
        
        reader1 = readerDao.save(reader1);
        
        Reader savedReader1 = readerDao.findById(reader1.getId());
        assertNotNull(savedReader1);
        assertEquals(2, savedReader1.getBooks().size());
        
        Book savedBook1 = bookDao.findById(book1.getId());
        assertNotNull(savedBook1);
        assertTrue(savedBook1.getReaders().size() >= 1);
    }
}
