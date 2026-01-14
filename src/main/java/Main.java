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
            authorDao.save(author);
            System.out.println("Saved author with id: " + author.getId());

            // 2. OneToOne
            Reader reader = new Reader("Ivan Ivanov");
            LibraryCard card = new LibraryCard("BC-12345");
            reader.setLibraryCard(card);
            readerDao.save(reader);
            System.out.println("Saved reader with id: " + reader.getId());

            // 3. ManyToMany
            Book book2 = new Book("Haidamaky");
            author.addBook(book2);
            authorDao.update(author);

            reader.addBook(book1);
            reader.addBook(book2);
            readerDao.update(reader);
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
