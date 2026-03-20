package vod.service.impl;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import vod.model.Author;
import vod.model.Book;
import vod.model.Library;
import vod.repository.AuthorDao;
import vod.repository.BookDao;
import vod.service.BookService;

import java.util.List;
import java.util.logging.Logger;

@Service
@Scope("prototype")
public class BookServiceBean implements BookService {

    private static final Logger log = Logger.getLogger(BookServiceBean.class.getName());

    private final AuthorDao authorDao;
    private final BookDao bookDao;

    public BookServiceBean(AuthorDao authorDao, BookDao bookDao) {
        log.info("Creating BookServiceBean");
        this.authorDao = authorDao;
        this.bookDao = bookDao;
    }

    @Override
    public List<Book> getAllBooks() {
        log.info("Searching all books...");
        return bookDao.findAll();
    }

    @Override
    public List<Book> getBooksByAuthor(Author a) {
        return bookDao.findByAuthor(a);
    }

    @Override
    public Book getBookById(int id) {
        return bookDao.findById(id);
    }

    @Override
    public Book addBook(Book b) {
        return bookDao.add(b);
    }

    @Override
    public List<Author> getAllAuthors() {
        return authorDao.findAll();
    }

    @Override
    public Author getAuthorById(int id) {
        return authorDao.findById(id);
    }

    @Override
    public Author addAuthor(Author a) {
        return authorDao.add(a);
    }

    @Override
    public List<Book> getBooksInLibrary(Library library) {
        return library.getBooks();
    }
}