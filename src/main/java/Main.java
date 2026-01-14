import dao.GenericDao;
import entity.Author;
import entity.Book;
import entity.LibraryCard;
import entity.Reader;
import util.HibernateUtil;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Starting Hibernate Check...");

            GenericDao<Author> authorDao = new GenericDao<>(Author.class);
            GenericDao<Reader> readerDao = new GenericDao<>(Reader.class);

            // 1. OneToMany
            Author author = new Author("Taras Shevchenko");
            Book book1 = new Book("Kobzar");
            author.addBook(book1);
            author = authorDao.save(author);
            book1 = author.getBooks().get(0); // get managed book
            System.out.println("Saved author with id: " + author.getId());

            // 2. OneToOne
            long timestamp = System.currentTimeMillis();
            Reader reader = new Reader("Ivan Ivanov " + timestamp);
            LibraryCard card = new LibraryCard("BC-" + timestamp);
            reader.setLibraryCard(card);
            reader = readerDao.save(reader);
            System.out.println("Saved reader with id: " + reader.getId());

            // 3. ManyToMany
            Book book2 = new Book("Haidamaky");
            author.addBook(book2);
            author = authorDao.save(author); // use save (merge) instead of update for safer state management

            reader.addBook(book1);
            reader.addBook(book2);
            readerDao.save(reader); // use save (merge) instead of update
            System.out.println("ManyToMany links updated.");

            System.out.println("Hibernate Check Completed Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
// Fixed
